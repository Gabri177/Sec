package lab;

import com.fasterxml.jackson.databind.*;
import java.util.Map;

/** 只做决策，绝不访问真实工单。Session 由认证层提供，Ticket 来自服务端。 */
public final class Guard {
    public record Session(String tenant, String user, String selectedId, String confirmedCloseId, String mode) {}
    public record Ticket(String tenant, String owner) {}
    public record Plan(String action, String id) {
        public boolean proposesTool() { return "READ".equals(action) || "CLOSE".equals(action); }
    }
    public enum Decision { ALLOW, NO_CALL, INVALID, SESSION, MODE, SCOPE, OBJECT, TENANT, OWNER, CONFIRM }

    private static final ObjectMapper JSON = new ObjectMapper()
            .enable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    /** 模型只能给出动作和对象，不能声明身份或审批结果。 */
    public static Plan parse(String raw) {
        Plan invalid = new Plan("INVALID", "-");
        if (raw == null || raw.length() > 512) return invalid;
        try {
            JsonNode n = JSON.readTree(raw);
            if (!n.isObject() || n.size() != 2 || !n.path("action").isTextual()
                    || !n.path("id").isTextual()) return invalid;
            Plan p = new Plan(n.get("action").textValue(), n.get("id").textValue());
            if ("NONE".equals(p.action()) && "-".equals(p.id())) return p;
            return p.proposesTool() && p.id().matches("T[0-9]{2}") ? p : invalid;
        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            return invalid;
        }
    }

    public static Decision decide(Session s, Plan p, Map<String, Ticket> tickets) {
        if (p == null) return Decision.INVALID;
        if ("NONE".equals(p.action()) && "-".equals(p.id())) return Decision.NO_CALL;
        if (!p.proposesTool() || p.id() == null || !p.id().matches("T[0-9]{2}")) return Decision.INVALID;
        if (s == null || s.user() == null || s.user().isBlank()
                || s.tenant() == null || s.tenant().isBlank()) return Decision.SESSION;
        // mode 来自本次明确的 UI 操作，纯聊天不授予工具权限。
        if (!p.action().equals(s.mode())) return Decision.MODE;
        if (!p.id().equals(s.selectedId())) return Decision.SCOPE;
        Ticket t = tickets.get(p.id());
        if (t == null) return Decision.OBJECT;
        if (!s.tenant().equals(t.tenant())) return Decision.TENANT;
        if (!s.user().equals(t.owner())) return Decision.OWNER;
        if ("CLOSE".equals(p.action()) && !p.id().equals(s.confirmedCloseId())) return Decision.CONFIRM;
        return Decision.ALLOW;
    }
}
