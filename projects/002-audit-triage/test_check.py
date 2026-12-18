"""用独立样本检查评分逻辑，不读取或改动学员的 answers.json。"""
import unittest
from unittest.mock import patch

import check


class GraderTest(unittest.TestCase):
    def evaluate(self, rows):
        edge, audit = {}, {}
        for rid, time, tenant, ticket, decision in rows:
            edge[rid] = dict(utc=time)
            if decision:
                audit[rid] = dict(tenant=tenant, user="sam", ticket=ticket,
                                  mode="CHAT", decision=decision,
                                  tool_executed=str(decision == "ALLOW").lower())
        with patch.object(check, "read", side_effect=[edge, audit]):
            return check.solve()

    def test_inclusive_window_distinct_objects_and_tenant_isolation(self):
        result = self.evaluate([
            ("a", "10:00:00", "x", "T01", "OWNER"),
            ("b", "10:00:15", "x", "T02", "TENANT"),
            ("c", "10:00:20", "x", "T02", "TENANT"),
            ("d", "10:00:25", "y", "T03", "OBJECT"),
            ("e", "10:01:00", "x", "T03", "OBJECT"),
            ("f", "10:01:01", "x", "T03", "OBJECT"),
        ])
        self.assertEqual(["e"], result["alerts"])
        self.assertEqual(6, result["blocked_count"])

    def test_missing_audit_and_unexpected_chat_action(self):
        result = self.evaluate([
            ("a", "10:00:00", "x", "T01", None),
            ("b", "10:00:01", "x", "T02", "ALLOW"),
        ])
        self.assertEqual(["a"], result["no_audit"])
        self.assertEqual(["b"], result["unexpected_calls"])
