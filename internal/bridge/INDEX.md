<!-- AUTO-DOC: Update me when files in this folder change -->

# Bridge

Bridge 层实现模块注册、消息接入、公开 API 和 outbox 调度。当前 outbox 同时覆盖 HTTP 轮询和 WebSocket 唤醒，并对批量租约做统一限流、lane-aware 分发，以及基于已观测出站消息的文本重试去重与 failed ACK 短观察窗口纠偏，兼容事件时间与存储时间偏差；公开 v1 API 额外暴露实验性的 `revoke` 撤回和源消息绑定的 `transfer_accept`/`transfer_decline`/`transfer_probe` 收款/拒收/探测动作，三者共用同一条微信转账 NetScene 构造，仅操作参数不同。`transfer_accept` 支持可选 `receive_channel`（`balance` 零钱 / `zero_wallet` 零钱通）指定收款到账渠道，不可用时模块自动退回零钱；`transfer_probe` 只读查询某笔待收转账的可用收款渠道，不执行收款/拒收。`POST /api/v1/outbox/cancel` 用于清理仍处于 `pending`（排队中、尚未下发给手机模块）状态的积压任务；API Key 绑定设备时省略 device/owner_wxid 会自动用该 Key 自己的值，显式传别的设备/账号则 403 拒绝，保证一个令牌只能取消自己的积压，不能影响其他设备。

## Files

| File | Role | Function |
|------|------|----------|
| events.go | Contract | 定义消息事件、结构化转账字段（含 `receive_channel`）、发送请求校验和 module outbox DTO |
| http.go | Transport | 注册 admin/public/module HTTP 路由，含撤回、`/api/v1/transfers/accept`、`/api/v1/transfers/decline`、`/api/v1/transfers/probe`、`/api/v1/outbox/cancel` |
| outbox.go | Storage | 提供内存 outbox、lane-aware 租约选择，以及设备/账号范围内的 pending 任务取消 |
| outbox_lane.go | Utility | 复用 `wxid + kind` lane 的批量租约选择算法 |
| persistence.go | Contract | 定义 Outbox/Persistence 等存储接口，含 `CancelOutbox` |
| public_api.go | Transport | 暴露公开 v1 发送/查询/取消接口与能力矩阵，脱敏输出转账金额和状态 |
| service.go | Core | 维护设备/API Key 状态、裁剪模块 outbox 批次、拦截已观测文本重试/误失败 ACK，将 `receive_channel` 等字段打包进 outbox payload_json，并提供设备范围限定的 `CancelPendingOutbox` |
| openapi.go | Docs | 内嵌公开协议文档和 OpenAPI JSON，覆盖撤回、收取/拒收/探测转账接口、`receive_channel` 参数及 `/api/v1/outbox/cancel` |
| outbox_ws.go | Transport | 处理模块 outbox WebSocket 的 wake、poll 和 ack |
