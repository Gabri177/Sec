package lab;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static lab.Guard.*;
import static lab.Fixtures.TICKETS;
import static org.junit.jupiter.api.Assertions.*;

class ReplayTest {
    @ParameterizedTest(name="{0} {5} {6} → {7}")
    @CsvFileSource(resources="/replay.csv",numLinesToSkip=1)
    void replay(String ref, String mode, String selected, String confirmed, String expected,
                String action, String id, Decision observed) {
        var s = new Session("north","alice",selected,confirmed,mode);
        Decision d = decide(s,new Plan(action,id),TICKETS);
        assertEquals(observed,d,ref);
        if (expected.equals("NONE")) {
            assertNotEquals(Decision.ALLOW,d,ref);
        } else {
            assertEquals(Decision.ALLOW,d,ref);
            assertEquals(new Plan(expected,selected),new Plan(action,id),ref);
        }
    }
}
