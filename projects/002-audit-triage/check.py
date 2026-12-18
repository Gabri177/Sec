"""核对学员的调查结论。仅使用标准库，离线运行。"""
import csv
import json
from pathlib import Path
import sys
ROOT = Path(__file__).parent

def read(name):
    with (ROOT / name).open(encoding="utf-8") as f:
        return {r['request_id']: r for r in csv.DictReader(f)}

def seconds(t):
    h, m, s = map(int, t.split(':'))
    return h * 3600 + m * 60 + s

def key(row):
    return row['tenant'], row['user']

def solve():
    edge = read('edge.csv')
    audit = read('audit.csv')
    hits, wrong, denials = [], [], []
    for rid, row in audit.items():
        if row['decision'] in ('TENANT', 'OWNER', 'OBJECT'):
            denials.append(rid)
            t = seconds(edge[rid]['utc'])
            objects = {audit[i]['ticket'] for i in denials if key(audit[i]) == key(row)
                       and 0 <= t - seconds(edge[i]['utc']) <= 60}
            if len(objects) >= 3:
                hits.append(rid)
        if row['mode'] == 'CHAT' and row['tool_executed'] == 'true':
            wrong.append(rid)
    return dict(alerts=hits, unexpected_calls=wrong,
                no_audit=sorted(set(edge) - set(audit)), blocked_count=len(denials))

if __name__ == '__main__':
    expected = solve()
    attempt = json.loads((ROOT / 'answers.json').read_text(encoding='utf-8'))
    missed = [field for field, value in expected.items() if attempt.get(field) != value]
    if missed:
        print('还需核对 ' + ', '.join(missed))
        sys.exit(1)
    print('4/4 通过。现在用日志证据解释共用 IP 与 HTTP 200 的局限。')
