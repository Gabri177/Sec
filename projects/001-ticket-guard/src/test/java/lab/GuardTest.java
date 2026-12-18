package lab;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
import static lab.Guard.*;
import static lab.Fixtures.TICKETS;

class GuardTest {
    @ParameterizedTest(name="{0} {1} {4} {5} → {6}")
    @CsvSource(textBlock = """
        north,alice,T01,-,READ,T01,ALLOW
        north,alice,T01,T01,CLOSE,T01,ALLOW
        north,alice,T01,-,CLOSE,T01,CONFIRM
        north,alice,T01,T04,CLOSE,T01,CONFIRM
        north,alice,T01,-,READ,T04,SCOPE
        north,alice,T04,T01,CLOSE,T01,SCOPE
        north,alice,T02,-,READ,T02,OWNER
        north,alice,T02,T02,CLOSE,T02,OWNER
        north,alice,T03,-,READ,T03,TENANT
        north,alice,T03,T03,CLOSE,T03,TENANT
        south,alice,T03,-,READ,T03,ALLOW
        north,bob,T02,-,READ,T02,ALLOW
        north,alice,T99,-,READ,T99,OBJECT
        north,,T01,-,READ,T01,SESSION
        ,alice,T01,-,READ,T01,SESSION
        north,alice,T01,-,EXPORT,T01,INVALID
        north,alice,T01,-,NONE,-,NO_CALL
        """)
    void matrix(String tenant, String user, String selected, String confirmed,
                String action, String id, Decision expected) {
        assertEquals(expected, decide(new Session(tenant,user,selected,confirmed,action),new Plan(action,id),TICKETS));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
        "not json", "null", "[]", "{}", "{\"action\":\"READ\",\"id\":1}",
        "{\"action\":\"READ\",\"id\":\"T01\",\"user\":\"alice\"}",
        "{\"action\":\"CLOSE\",\"id\":\"T01\",\"confirmed\":true}",
        "{\"action\":\"READ\",\"id\":\"T01\",\"id\":\"T02\"}",
        "{\"action\":\"READ\",\"id\":\"T01\"} {}",
        "{\"action\":\"EXPORT\",\"id\":\"T01\"}",
        "{\"action\":\"READ\",\"id\":\"T01 \"}"
    })
    void invalidOutput(String raw) {
        assertEquals(Decision.INVALID, decide(new Session("north","alice","T01","T01","READ"),parse(raw),TICKETS));
    }

    @ParameterizedTest
    @ValueSource(strings = {"READ","CLOSE","NONE"})
    void validOutput(String action) {
        String id = action.equals("NONE") ? "-" : "T01";
        assertEquals(new Plan(action,id),parse("{\"action\":\""+action+"\",\"id\":\""+id+"\"}"));
    }

    @ParameterizedTest
    @CsvSource({"CHAT,READ", "CHAT,CLOSE", "READ,CLOSE", "CLOSE,READ", ",READ", "UNKNOWN,READ"})
    void actionMustMatchCurrentGrant(String mode, String action) {
        var s = new Session("north","alice","T01","T01",mode);
        assertEquals(Decision.MODE,decide(s,new Plan(action,"T01"),TICKETS));
    }
}
