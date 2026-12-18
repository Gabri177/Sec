# Sec · 安全工程实战

[![CI](https://github.com/Gabri177/Sec/actions/workflows/security-labs.yml/badge.svg)](https://github.com/Gabri177/Sec/actions/workflows/security-labs.yml)

这里收录 AI 应用安全、Web 安全和网络防守项目。每个项目都能独立运行，使用合成数据或明确授权的实验环境。

## 项目索引

| 编号 | 项目 | 技术栈 | 可以验证什么 |
| --- | --- | --- | --- |
| 001 | [Ticket Guard · 工单助手安全评测](projects/001-ticket-guard/) | Java 17、JUnit、Ollama | [两轮模型实测](projects/001-ticket-guard/reports/02-fixed.md)与 55 个回归测试，复现并修复纯聊天场景下的错误放行 |
| 002 | [Audit Triage · HTTP 日志调查](projects/002-audit-triage/) | Python 3 标准库 | 关联两份日志，检查异常访问和意外工具调用，用评分脚本核对 4 项结论 |

## 快速开始

在仓库根目录运行以下命令。默认验证不需要模型、云端账号或 API 密钥。

```bash
mvn -B -f projects/001-ticket-guard/pom.xml test
python3 -m unittest discover -s projects/002-audit-triage
```

[第一关](projects/001-ticket-guard/docs/01-first.md)和[第二关](projects/002-audit-triage/README.md)各有独立的练习验收命令。未作答时练习会报错，CI 只检查基线和评分器。

## 学习与复盘

- [六周学习计划、赛事与凭证](docs/roadmap.md)
- [个人项目与比赛成果模板](evidence/portfolio.md)

项目按 `projects/三位编号-英文短名/` 递增归档。项目自己的源码、测试、样本、说明和报告都放在对应目录。跨项目资料放在 `docs/`，可公开的成果记录放在 `evidence/`。基线由 AI 辅助搭建，练习完成情况以实际提交和验证记录为准。
