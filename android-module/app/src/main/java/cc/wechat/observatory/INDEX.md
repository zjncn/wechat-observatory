<!-- AUTO-DOC: Update me when files in this folder change -->

# Observatory Module

该目录承载 Android 侧微信适配逻辑和配置入口。发送链路支持按 `wxid + kind` 分 lane 并发执行并保留同 lane 顺序；但 `link`/`mini_program`/`chat_history` 这三种基于微信 appmsg 转发管线的发送会额外过一道全局锁（`APPMSG_SEND_LOCK`），不同 wxid 的 lane 并发触发时，微信内部对相同内容的 appmsg 解析/发送对象似乎存在跨调用共享状态，并发发送会互相破坏导致双方都查不到对应的本地消息记录（`...no outgoing appmsg message was recorded`，典型表现为同一批次、不同目标的 link 消息同时失败），加锁后这三种类型在本进程内始终串行执行以消除该竞态；入站图片链路会排除微信缩略图，并在 8.0.76/8.0.77 上触发大图/原图下载后再上报；入站群聊在手机内解析 `msgSource` 为安全的 `at_self` 标记；语音只允许按消息记录精确绑定，禁止跨会话使用“最近文件”兜底；另提供实验性的撤回和源消息绑定的收款/拒收/探测分支（三者共用同一条微信转账 NetScene 构造，仅操作参数不同）。收款分支支持按 `receive_channel`（`balance`/`zero_wallet`）从转账自带的 `recv_account_info` 渠道列表里动态选用零钱或零钱通，渠道不可用时退回默认的零钱并记录日志；探测分支只发起查询、反射 dump 渠道字段，不执行收款/拒收，便于微信更新后重新定位混淆字段。

## Files

| File | Role | Function |
|------|------|----------|
| HookEntry.java | Runtime | Hook 微信数据库、上传消息，调度原图下载、媒体重试、outbox 并发发送（link/mini_program/chat_history 全局串行化以避免 appmsg 管线并发竞态）、撤回、转账收款/拒收/渠道探测，并支持按 `receive_channel` 动态选择零钱/零钱通收款渠道 |
| InboundImagePolicy.java | Media | 过滤 `th_` 等微信缩略图并生成仅指向大图/原图的候选文件名 |
| InboundMentionPolicy.java | Routing | 在手机内解析群消息 `msgSource`，仅输出当前账号是否为 @目标 |
| TenpaySignFallback.java | Payment | 在 Android 分身环境无法解析 Tenpay JNI 时，为模块构造的转账请求提供线程隔离的原生兼容签名 |
| TransferMessageParser.java | Payment | 纯 Java 解析 `wcpayinfo`，校验待收状态、分币金额、收付款人和确认参数 |
| WeChatVersionSymbols.java | Compatibility | 按运行时结构签名选择微信 8.0.75/8.0.76/8.0.77 混淆符号、发送方法与原图下载能力 |
| SettingsActivity.java | UI | 暴露模块轮询与出站并发配置 |
| BridgeConfigProvider.java | Config | 向微信进程导出可读取的模块设置 |
| BridgeConfigReceiver.java | Config | 接收外部配置广播并刷新镜像配置 |
