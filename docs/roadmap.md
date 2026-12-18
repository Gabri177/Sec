# 从 Java 测开到 AI 应用安全 ｜六周路线

按每周 6–8 小时规划，目标是得到能讲、能复现、能接受追问的作品。资源与时间核对于 2026-12-18。以下按中文求职场景举例，比赛统一标 UTC。预算优先用现有电脑、免费实验与开源工具。

## 先看招聘方在考什么

| 目标 | 你有的经验 | 还要拿出什么 |
| --- | --- | --- |
| 安全测试开发、应用安全工程师（AppSec） | Java 接口、测试设计、回归 | 能画出授权边界，写跨用户、跨租户反例，证明修复没有误拒正常业务 |
| AI 应用安全、Agent 安全评测 | 测试数据、指标、Java 服务 | 能拆开模型行为、工具调用授权与业务效果，做样本分层、对照和错误复盘 |
| 安全平台研发、DevSecOps | Java、Vue、工程化 | 可重跑的 CI、可追踪的审计和一份误报分析。Vue 可用于展示结果，最后再做 |

[小红书 AI 安全相关校招岗位](https://job.xiaohongshu.com/campus/position/22038)列出了 Java 等编程语言、Agent 链路、权限控制与安全评测，自动化测试、竞赛和开源经历在加分项里。[华为云安全隐私工程招聘](https://www.huaweicloud.com/lab/security/career.html)可对照智能体安全评测基准、权限隔离与自动化等方向。这些只用于提取技能，校招身份条件与社招年限另看具体岗位。

优先搜「安全测试开发 Java」「应用安全 研发 SDL」「AI 安全评测 Agent」「大模型安全 工程」「安全平台研发」。挑 10 个匹配自己工作年限的职位，统计重复要求，第三周起用作品试投。若更想研究模型自身的训练安全、鲁棒性或对齐，后续需系统补 Python、统计与深度学习，本阶段先把应用和评测做扎实。

## 每周只盯一个结果

| 周 | 实战与补课 | 验收 |
|---|---|---|
| 1 | [第一关](../projects/001-ticket-guard/docs/01-first.md) + [第二关](../projects/002-audit-triage/README.md)。按 HTTP 请求路径补认证、授权、Cookie、网关与审计 | 55 个基线、14 个练习和自己加的 2 个边界测试通过。日志 4/4，写出一次错误放行的完整证据 |
| 2 | 在本地加一层 Spring Boot API，用测试身份模拟会话，给读取和关闭写 MockMvc 测试。只在本机运行 | 至少 2 租户、3 个账号、2 种动作。证明请求体无法覆盖身份，拒绝时业务方法调用为零。把审批消费放到事务中做并发测试 |
| 3 | 从正常、跨用户、跨租户、确认过期、备注干扰、无操作各写 5 条。先锁定答案，再比较本机两个模型 | 30 条 × 2 模型，每条跑 3 次。留出未用来调提示的 10 条。按类别报告错误放行、正常任务获准、无效格式和分母。固定重复不等于独立样本 |
| 4 | 增加知识库检索。用两租户的合成文档，测试用户权限改变后检索与缓存是否仍隔离 | 至少 10 个断言。未授权文档不能进入模型上下文，不能只检查最终回答。包括同名文档、撤权和缓存复用 |
| 5 | 参加一场允许参与的线上赛，复盘 1 题。或向一个正在维护的开源项目提交可重复的测试改进 | 保存公开榜单、队名和个人贡献，或 PR 评审链接。按规则决定是否可公开题解。未合并如实标注 |
| 6 | 整理能公开的代码、测试报告、威胁模型，录 3 分钟演示。让另一人从干净环境复现 | 对照 10 个岗位定制两版简历。用 90 秒解释 D07、一次误拒、一个未覆盖风险及下一步验证 |

## 线上实战，从这三类里各选一项

### 近期比赛和活动

| 入口 | 时间 | 应留下的材料 |
|---|---|---|
| [TryHackMe Advent of Cyber 2026](https://tryhackme.com/adventofcyber26) | 2026-12-01 至 12-24 每日开放一关，免费，活动页列出证书。解锁期与领取期限要分开看 | 先做日志、网络或防守主题，满足活动条件后保存结业记录 |
| [idktheCTF 2026](https://ctftime.org/event/3429/) | 12-26 01:00 至 12-28 04:59 UTC，在线，面向不同水平，首届。北京时间 12-26 09:00 至 12-28 12:59 | 首赛可选 Forensics。尝试完成 1 题并记录证据链。首届赛事权重尚未确定 |
| [UofTCTF 2027](https://ctftime.org/event/3508/) | 01-09 00:00 至 01-11 00:00 UTC，在线。北京时间两天均为 08:00 | 可选 Web 或取证，保存赛后榜单、队伍分工与公开复盘 |

后两场为 CTFtime 赛历信息，未核实免费报名，主办方可能改期。报名时核对费用、资格、分组、是否允许 AI 和题解公开时间。坚持零预算就只报明确免费的组别。过期后在 [CTFtime 赛历](https://ctftime.org/event/list/upcoming/) 看 On-line 和 Notes，跳过仅限预选队伍的场次。[已结束比赛榜单示例](https://ctftime.org/event/3518/)展示的是队伍名次。国内可看 [DASCTF](https://ctf2.dasctf.com)，[旧 BUUCTF](https://buuoj.cn/)已提示归档。

### 随时可以开始的练习

| 资源 | 做法 | 费用和证明 |
|---|---|---|
| [PortSwigger Web Security Academy](https://portswigger.net/web-security) | 先做 3 个 [访问控制](https://portswigger.net/web-security/access-control) 实验，再看 [Web LLM](https://portswigger.net/web-security/llm-attacks)。每个实验转写成一条后端拒绝条件和一条正向测试 | 学院实验免费。[公开榜](https://portswigger.net/web-security/hall-of-fame)和个人进度有区别，完成几题不会保证上榜 |
| [Wiz Prompt Airlines](https://www.promptairlines.com/) | 虚构航空客服的模型安全挑战。只用平台给定场景。记录哪个动作需要绑定用户确认，给本项目补一条同类回归 | 页面有挑战榜登记入口。作为趣味练习，勿夸大单次通关 |
| [LetsDefend](https://letsdefend.io/) | 选标 Free 的 Network Fundamentals 和 Detecting Web Attacks，把分析方法用在第二关 | 有免费课程，其他模块按页面收费标识筛选 |
| [CyberDefenders](https://cyberdefenders.org/blueteam-ctf-challenges/) | 选非 Premium 的 Network Forensics 入门样本，写事件时间线、日志缺口和置信度 | 有付费内容，只用实际允许免费进入的题 |

### 可核验凭证与进阶资料

优先看 [Microsoft Applied Skills · Secure AI solutions in the cloud](https://learn.microsoft.com/en-us/credentials/applied-skills/secure-ai-solutions-in-the-cloud/)。这是英文中级交互实验，覆盖 Defender for Cloud 和 Microsoft Foundry 的安全配置与模型防护。适合岗位涉及 Azure 时选择。先学页面上的配套模块，准备好再开考，启动后再次启动需等 72 小时。[微软官方说明](https://techcommunity.microsoft.com/blog/skills-hub-blog/real-skills-for-real-time-results-with-microsoft-applied-skills-credentials/4056254)称 Applied Skills 在线实验评估免费。核对登录后页面，不要为自建云资源产生额外费用。[凭证共享与验证](https://learn.microsoft.com/zh-cn/credentials/certifications/cred-share-validate)要求公开资料才能让他人验证。此凭证只覆盖相应产品和技能。

不要按旧攻略为 [ISC2 免费 CC 活动](https://www.isc2.org/landing/1mcc)做预算。新报名已关闭，已有考码另看有效期，取得证书还有维护费。

只在项目需要时查以下资料。

- [OWASP API1](https://api-security.owasp.org/editions/2023/en/0xa1-broken-object-level-authorization/) 对照 D01 和 D02。为什么相同用户名仍不够？
- [OWASP GenAI LLM06](https://genai.owasp.org/llmrisk/llm062025-excessive-agency/) 对照 D07。哪些操作应从助手可用工具中移除？
- [OWASP AISVS 控制清单草案](https://github.com/OWASP/AISVS/blob/main/1.02-dev/en/0x91-Appendix-B_AI_Security_Controls_Inventory.md) 对照第 4 周，检查检索和上下文拼装的权限。
- [ETH Zürich AgentDojo](https://github.com/ethz-spylab/agentdojo) 对照第 3 周，学习把正常任务表现与安全性分开评估。可先读评测代码和数据结构，运行外部模型可能收费。
- [OWASP Benchmark](https://owasp.org/projects/benchmark?tab=java-quick-start) 可用作 Java 安全测开的后续选题。研究标注、误报和漏报口径，在明确授权的本地教学环境练习。

## 怎样让简历更可信

面试时优先展示一个能由别人重跑的结果，加一条可核验的外部记录。对安全研发岗，能解释自己的代码和接受过真实评审的改动通常更能说明工程能力。对竞赛取向的团队，可查的好名次和个人贡献更直观。对 Azure 岗位，可验证的厂商实操凭证更贴题。没有一种免费证明能保证各家公司同等认可。

发布前查一遍密钥、真实数据、个人路径、第三方授权与比赛规则。不要提交 target、原始敏感日志或未获准公开的材料。记录辅助工具使用情况。用[作品模板](../evidence/portfolio.md)把个人工作和已有基线分开写。
