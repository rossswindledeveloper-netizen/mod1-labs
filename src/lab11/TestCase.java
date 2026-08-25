package lab11;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TestCase {

    @Test
    public void testLoginEmptyUserId() {

        String userId = "";
        String password = "Freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }

    @Test
    public void testLoginNullUserId() {

        String userId = null;
        String password = "Freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }

    @Test
    public void testLoginEmptyPassword() {

        String userId = "Ross1234";
        String password = "";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }

    @Test
    public void testLoginPasswordTooShort() {

        String userId = "Ross1234";
        String password = "Fred99";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }

    @Test
    public void testLoginPasswordWithoutUppercase() {

        String userId = "Ross1234";
        String password = "freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }

    @Test
    public void testLoginPasswordWithoutDigit() {

        String userId = "Ross1234";
        String password = "Freddyyy";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }

    @Test
    public void testLoginValidDetails() {

        String userId = "Ross1234";
        String password = "Freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertTrue(actual);
    }
    
    @Test
    public void testLoginUserIdTooShort() {

        String userId = "Ross";
        String password = "Freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);

        assertFalse(actual);
    }
}