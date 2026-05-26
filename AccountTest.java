import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    private Account a;

    @BeforeEach
    void setUp(){
        a = new Account();
    }

    @org.junit.jupiter.api.Test
    void getAge() {
    }

    @org.junit.jupiter.api.Test
    void setAge() {
    }

    @org.junit.jupiter.api.Test
    void getIncome() {
    }

    @org.junit.jupiter.api.Test
    void setIncome() {
    }

    @org.junit.jupiter.api.Test
    void getCredit_score() {
    }

    @org.junit.jupiter.api.Test
    void setCredit_score() {
    }

    @org.junit.jupiter.api.Test
    void getContract() {
    }

    @org.junit.jupiter.api.Test
    void setContract() {
    }

    @org.junit.jupiter.api.Test
    void createAccount() {
        //Account a = new Account();


        assertEquals("Invalid input", a.createAccount(17, 252.5, 575, true));
        assertEquals("Invalid input", a.createAccount(66, 252.5,575,true));
        assertEquals("Invalid input", a.createAccount(17, 252.5, 575, true));
        assertEquals("Invalid input", a.createAccount(41,4.9,575, true));
        assertEquals("Invalid input", a.createAccount(41,500.1,575, true));
        assertEquals("Invalid input", a.createAccount(41,252.5,851, true));

    }

    @org.junit.jupiter.api.Test
    void assess() {
        //R1
        assertEquals("REJECT", a.assess(30.0, 300, true));
        assertEquals("REJECT", a.assess(30.0, 500, false));
        //R2
        assertEquals("REJECT", a.assess(14.9, 501, true));
        assertEquals("REJECT", a.assess(14.9, 700, false));
        assertEquals("REJECT", a.assess(14.9, 600, false));
        //R3
        assertEquals("REJECT", a.assess(14.9, 701, false));
        assertEquals("REJECT", a.assess(14.9,850, false));
        assertEquals("REJECT", a.assess(14.9, 775, false));
        //R4
        assertEquals("MANUAL REVIEW",a.assess(14.9, 701, true));
        assertEquals("MANUAL REVIEW", a.assess(14.9, 850, true));
        assertEquals("MANUAL REVIEW", a.assess(14.9, 775, true));
        //R5
        assertEquals("MANUAL REVIEW", a.assess(15.1, 701, false));
        assertEquals("MANUAL REVIEW", a.assess(499.9, 850, false));
        //R6
        assertEquals("APPROVE", a.assess(15.1, 701, true));
        assertEquals("APPROVE", a.assess(499.9, 850, true));
        //R7
        assertEquals("MANUAL REVIEW", a.assess(15.1, 501,false));
        assertEquals("MANUAL REVIEW", a.assess(499.9, 700, false));
        //r8
        assertEquals("APPROVE", a.assess(15.1, 501, true));
        assertEquals("APPROVE", a.assess(499.9, 700, true));
    }
}