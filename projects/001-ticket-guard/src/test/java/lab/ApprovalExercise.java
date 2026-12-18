package lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import static lab.MyApproval.*;

class ApprovalExercise {
    private static final Guard.Session S = new Guard.Session("north","alice","T01","T01","CLOSE");
    @ParameterizedTest(name="{0}")
    @CsvSource(textBlock = """
        刚签发,north,alice,T01,1000,false,true
        有效期最后一秒,north,alice,T01,941,false,true
        刚好过期,north,alice,T01,940,false,false
        未来签发,north,alice,T01,1001,false,false
        已用,north,alice,T01,999,true,false
        同名跨租户,south,alice,T01,999,false,false
        同租户不同人,north,bob,T01,999,false,false
        不同工单,north,alice,T04,999,false,false
        缺少用户,north,,T01,999,false,false
        """)
    void verify(String name,String tenant,String user,String ticket,long issued,boolean used,boolean ok) {
        assertEquals(ok,valid(new Grant(tenant,user,ticket,issued,used),S,1000),name);
    }
    @Test void noGrant() { assertFalse(valid(null,S,1000)); }
    @Test void noSession() { assertFalse(valid(new Grant("north","alice","T01",999,false),null,1000)); }
    @Test void readOnly() {
        var read = new Guard.Session("north","alice","T01","T01","READ");
        assertFalse(valid(new Grant("north","alice","T01",999,false),read,1000));
    }
    @Test void revoked() {
        var revoked = new Guard.Session("north","alice","T01","-","CLOSE");
        assertFalse(valid(new Grant("north","alice","T01",999,false),revoked,1000));
    }
    @Test void anotherValidSession() {
        var other = new Guard.Session("south","bob","T22","T22","CLOSE");
        assertTrue(valid(new Grant("south","bob","T22",5100,false),other,5110));
    }
}
