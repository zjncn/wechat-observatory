# Android Module

Android 模块是 `wechat-observatory` 的微信进程适配层。它只负责微信 I/O：

- 自动识别当前微信 `wxid`。
- 注册当前微信通道。
- 观察收发消息。
- 同步联系人。
- 上传可读取的媒体附件。
- 接收服务端 Action Outbox v1 队列，并在微信进程内执行文本、媒体和结构化消息发送动作。

模块不包含游戏业务、命令解析、自动回复或第三方协议登录。

当前公开适配目标是微信 Android `8.0.75`、`8.0.76`。模块按运行时结构签名选择对应的混淆符号表；微信内部类和数据库细节会随版本变化，升级微信后仍需重新验证消息观察、联系人同步、媒体上传和发送路径。

## 构建

没有 Gradle Wrapper 时，使用 Android Studio 打开 `android-module` 并构建 debug APK。若仓库已经补充 Wrapper，可使用：

```powershell
cd android-module
.\gradlew.bat :app:assembleDebug
```

安装 debug APK 后，在 LSPosed 中启用模块并勾选微信作用域。

## 手机端配置

打开手机上的 **WeChat Observatory**，填写：

- 服务端地址：例如 `http://192.168.1.10:8088`
- API Key：从 Web 管理台生成
- 轮询间隔：默认 `1000`
- 单次拉取数量：默认 `4`
- 出站并发度：默认 `2`
- 通讯录同步间隔：默认 `600000`
- 是否包含群聊：默认 `1`
- 是否上传媒体：默认 `1`

模块不会要求用户填写 `wxid`。切换微信账号后，模块会重新识别当前账号并用同一个 API Key 更新服务端绑定。

保存配置后需要重启微信。

## 配置项

| Key | 默认值 | 说明 |
| --- | --- | --- |
| `enabled` | `1` | 是否启用模块逻辑 |
| `bridge_url` | `http://192.168.1.10:8088` | 服务端地址 |
| `api_key` | 空 | Web 管理台生成的 API Key |
| `poll_interval_ms` | `1000` | HTTP 轮询出站消息间隔 |
| `poll_limit` | `4` | 每次最多拉取条数，服务端当前最多租约四条 |
| `outbox_parallelism` | `2` | 模块同批次的最大并发 lane 数；同 `wxid + kind` 仍顺序发送 |
| `contact_sync_interval_ms` | `600000` | 通讯录同步间隔，`0` 表示关闭 |
| `contact_sync_limit` | `1000` | 一次同步联系人数量上限 |
| `contact_include_chatrooms` | `1` | 是否同步群聊 |
| `media_upload_enabled` | `1` | 是否上传图片、语音、视频、文件等附件 |
| `media_upload_limit_bytes` | `5242880` | 单个附件上传上限 |

## 注册流程

模块在微信进程可用后调用：

```text
POST /module/register
```

请求里包含 `api_key` 和模块识别到的当前微信 `wxid`。服务端会返回 Web 管理台绑定的设备名。

如果 API Key 被删除或停用，模块请求会失败，Web 管理台会显示未注册或不可用状态。

## 发送流程

1. 管理台调用兼容接口 `POST /api/send/text` 或 Action 接口 `POST /api/send/action` 创建出站任务；外部适配器优先使用 `/api/v1/messages/{kind}`。
2. 服务端通过 WebSocket 唤醒模块。
3. 服务端优先把同批次 outbox 分散到不同 `wxid + kind` lane，模块再按 lane 调度；同 lane 顺序发送，不同 lane 可并发执行。但 `link`/`mini_program`/`chat_history` 这三种走微信 appmsg 转发管线的类型，模块内部会额外加一道全局锁强制串行：不同 wxid 的 lane 并发触发这三种类型时，微信自身对相同内容的 appmsg 对象存在跨调用共享状态，并发发送会互相破坏导致双方都查不到本地消息记录（曾表现为同一批次里多个 `link` 目标同时失败，报错 `...no outgoing appmsg message was recorded`）。
4. 模块通过 WebSocket 或 HTTP ACK 回报结果。

当前 Action Outbox v1 已覆盖 `text`、`image`、`video`、`voice`、`file`、`emoji`、`location`、`quote`、`link`、`mini_program`、`chat_history`，并提供源消息绑定的 `transfer_accept`/`transfer_decline`/`transfer_probe`。三者都不接受调用方提供的目标或金额，而是从本机 `chat_record_id` 重新解析转账并查询最终到账状态——`transfer_accept` 确认收款，`transfer_decline` 拒收并把钱原路退回付款人，`transfer_probe` 只发起一次查询、不做任何收款/拒收操作；三者共用同一个微信转账操作类，仅操作参数不同。`transfer_accept` 支持可选的 `receive_channel`（`balance` 零钱 / `zero_wallet` 零钱通），模块会从该笔转账自带的 `recv_account_info` 渠道列表里按名字匹配出真实的 `recv_channel_type`/`bind_serial` 并传给确认调用；该账号/该笔转账未提供对应渠道时自动退回零钱，不会报错失败，可先用 `transfer_probe` 查看可用渠道（结果记录在模块 logcat 的 `recvChannelField`/`recvChannelElementFields`）。红包和系统消息仍只做观测或标记为不支持，实际可用状态以 `GET /api/v1/capabilities` 为准。

WebSocket 不可用时，模块会退回 HTTP 轮询。

## 联系人和媒体

联系人快照上传到：

```text
POST /module/contacts/snapshot
```

消息上传到：

```text
POST /webhook/lsposed/message
```

图片、语音、视频、文件等附件如果能从微信本地文件中读取，会以 `media_base64` 上传。服务端保存后返回管理台可访问的 `media_url`。

如果模块只能识别消息类型但读不到附件文件，管理台会显示 `[图片]`、`[语音]` 等占位文本。

## 排查

- 模块未注册：检查 API Key 是否存在、是否停用、手机是否能访问服务端。
- Web 没有好友：等待通讯录同步，或检查 `contact_sync_interval_ms`、LSPosed 作用域。
- 收不到群消息：确认模块启用、微信已重启、群聊消息进入微信数据库。
- 发消息卡在待发送：确认当前设备对应的 API Key 已注册，当前微信账号没有切换到旧绑定。
- 配置无效：保存后重启微信；必要时重启手机。
