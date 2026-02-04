import junit.framework.TestCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountManagerTest extends TestCase {
    AccountManager am;
    @BeforeEach
    public void setUp() {
        am = new AccountManager();
    }
    @Test
    public void testInitial(){
        assertTrue(am .accountExists("Patrick"));
        assertTrue(am .accountExists("molly"));
        assertNotNull(am.getAccount("patrick","1234"));
        assertNotNull(am.getAccount("molly","FloPup"));
    }
    @Test
    public void testAddAccount() {
        assertTrue(am.addAccount("john","12"));
        assertFalse(am.addAccount("john","12"));
        assertTrue(am.addAccount("johnDoe","123"));
        Account a = am.getAccount("john","12");
        assertEquals("john",a.getName());
        assertTrue(am .accountExists("Patrick"));
    }
    @Test
    public void testAccountExists() {
        assertTrue(am.accountExists("Patrick"));
        assertTrue(am.accountExists("molly"));
        assertTrue(am.addAccount("john","12"));
        assertTrue(am.addAccount("johnDoe","123"));
        assertTrue(am.addAccount("johnDoe2","123"));
        assertTrue(am.accountExists("john"));
        assertTrue(am.accountExists("johnDoe"));
        assertTrue(am.accountExists("johndoe"));
        assertTrue(am.accountExists("Johndoe"));
        assertTrue(am.accountExists("Johndoe2"));
        assertTrue(am.accountExists("Patrick"));

        assertFalse(am.accountExists("johl"));
        assertFalse(am.accountExists("johndo"));
        assertFalse(am.accountExists(null));
        assertFalse(am.accountExists("george"));
    }
    @Test
    public void testGetAccount() {
        assertTrue(am.addAccount("john","12"));

        Account a = am.getAccount("john","12");
        Account b = am.getAccount("Patrick","1234");
        assertEquals("john",a.getName());
        assertEquals("Patrick",b.getName());
        assertEquals("1234",b.getPassword());
        assertEquals("12",a.getPassword());
        assertNull(am.getAccount("george","12"));
        assertNull(am.getAccount("john","123"));



    }



}