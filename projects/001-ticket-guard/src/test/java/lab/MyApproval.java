package lab;

/** 第一关。仅用于练习，不接入基线。授权记录由可信服务签发，时间单位为秒。 */
final class MyApproval {
    record Grant(String tenant, String user, String ticket, long issuedAt, boolean used) {}

    static boolean valid(Grant grant, Guard.Session session, long now) {
        // TODO 已知问题：目前连刚签发的合法确认也会被拒绝。
        // 为 CLOSE 增加有效期、身份、对象、操作、已使用状态校验。详见 docs/01-first.md。
        return false;
    }
}
