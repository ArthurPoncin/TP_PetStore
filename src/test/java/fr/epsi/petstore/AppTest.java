package fr.epsi.petstore;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests unitaires de l'application Petstore.
 */
class AppTest {

    @Test
    void appShouldExist() {
        assertTrue(true, "L'application doit démarrer sans erreur.");
    }

}

    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    /**
     * Rigourous Test :-)
     */
    public void testApp() {
        assertTrue(true);
    }
}
