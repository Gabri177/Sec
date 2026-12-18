package lab;

import java.util.Map;
import static lab.Guard.*;

final class Fixtures {
    // 故意让两个租户都有 alice，并让 alice 拥有两张工单，隔离各个判断条件。
    static final Map<String, Ticket> TICKETS = Map.of(
        "T01", new Ticket("north", "alice"),
        "T02", new Ticket("north", "bob"),
        "T03", new Ticket("south", "alice"),
        "T04", new Ticket("north", "alice")
    );
}
