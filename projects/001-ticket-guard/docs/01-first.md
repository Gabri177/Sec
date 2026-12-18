# 第一关 ｜给关闭确认加上 60 秒有效期

**交付目标**　让合法确认能用，过期或与本次请求无关的确认不能用。预计 30–45 分钟。

### 先读 5 分钟

在[初版](../reports/01-initial.md)和[复测](../reports/02-fixed.md)中找到 D07。用自己的话回答为什么 OWNER 检查无力阻止这次操作。再看 D04，用户确认关闭 T01，能否拿这份确认来关闭同样属于自己的 T04？

### 再写 20 分钟

进入 `projects/001-ticket-guard/`，执行 `mvn -o -Dtest=ApprovalExercise test`。在输出中找出“刚签发”和“有效期最后一秒”为什么失败。打开 [MyApproval.java](../src/test/java/lab/MyApproval.java)，只实现 valid。测试入口在 [ApprovalExercise.java](../src/test/java/lab/ApprovalExercise.java)。

假定服务端保存了一份确认记录 Grant。本题的时间是非负 Unix 秒，now 是服务端当前时间。仅当以下条件同时成立时返回 true。

- grant、session 都存在。租户、账号、工单编号齐全有效。记录与当前会话的租户、账号相同。
- 关闭操作模式为 CLOSE。记录中的工单与选中工单、当前确认的工单三者一致。工单格式为 T 后接两位数字，短横线表示无确认。
- 记录还没用过，签发时间不晚于当前时间，年龄小于 60 秒。年龄为 0 或 59 秒时仍有效，60 秒时已失效。

建议按“先排除空值 → 校验绑定关系 → 判断时间窗口”的顺序写。先独立完成再展开提示。

<details><summary>Java 提示</summary>

record 的访问器是 grant.issuedAt() 和 session.selectedId()。字符串用 equals 比较。两边都是 null 时 Objects.equals 会返回 true，先确认字段是有效值。时间比较时先排除未来时间和负时间，再计算年龄。不要把样本中的租户名和工单号写死。
</details>

### 最后验收 10 分钟

```bash
mvn -o -Dtest=ApprovalExercise test
mvn -o test
```

- [ ] 独立练习通过 14/14，已有回归通过 55/55。原始测试未删改。
- [ ] 自己再加 2 个测试，建议选“两边账号都为空字符串”和“选中对象变了，旧确认仍在”。说明为什么原 14 条不够。
- [ ] 在[个人记录](../../../evidence/portfolio.md)写下失败原因、修复和一个仍然存在的风险。

**面试追问**　如果两个请求同时读取到 used=false，纯函数 valid 能保证只关闭一次吗？试着画出线程交错顺序。进阶时在同一个事务内做条件更新、检查受影响行数和业务写入，并加入双线程测试。本关只验证资格，不做持久化或消费。

下一步进入[第二关](../../002-audit-triage/README.md)。如果需要代码评审，可以直接说“检查第一关，先给提示，不给完整解答”，我会从你改动的文件和实际测试结果开始。
