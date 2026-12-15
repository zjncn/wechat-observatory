<!-- AUTO-DOC: Update me when files in this folder change -->

# Bridge

Bridge 层实现模块注册、消息接入、公开 API 和 outbox 调度。当前 outbox 同时覆盖 HTTP 轮询和 WebSocket 唤醒，并对批量租约做统一限流、lane-aware 分发，以及基于已观测出站消息的文本重试去重与 failed ACK 短观察窗口纠偏，兼容事件时间与存储时间偏差；公开 v1 API 额外暴露实验性的 `revoke` 撤回和源消息绑定的 `transfer_accept`/`transfer_decline`/`transfer_probe` 收款/拒收/探测动作，三者共用同一条微信转账 NetScene 构造，仅操作参数不同。`transfer_accept` 支持可选 `receive_channel`（`balance` 零钱 / `zero_wallet` 零钱通）指定收款到账渠道，不可用时模块自动退回零钱；`transfer_probe` 只读查询某笔待收转账的可用收款渠道，不执行收款/拒收。

## Files

| File | Role | Function |
|------|------|----------|
| events.go | Contract | 定义消息事件、结构化转账字段（含 `receive_channel`）、发送请求校验和 module outbox DTO |
| http.go | Transport | 注册 admin/public/module HTTP 路由，含撤回、`/api/v1/transfers/accept`、`/api/v1/transfers/decline`、`/api/v1/transfers/probe` |
| outbox.go | Storage | 提供内存 outbox 和 lane-aware 租约选择 |
| outbox_lane.go | Utility | 复用 `wxid + kind` lane 的批量租约选择算法 |
| public_api.go | Transport | 暴露公开 v1 发送/查询接口与能力矩阵，脱敏输出转账金额和状态 |
| service.go | Core | 维护设备/API Key 状态、裁剪模块 outbox 批次、拦截已观测文本重试/误失败 ACK，并将 `receive_channel` 等字段打包进 outbox payload_json |
| openapi.go | Docs | 内嵌公开协议文档和 OpenAPI JSON，覆盖撤回、收取/拒收/探测转账接口及 `receive_channel` 参数 |
| outbox_ws.go | Transport | 处理模块 outbox WebSocket 的 wake、poll 和 ack |
