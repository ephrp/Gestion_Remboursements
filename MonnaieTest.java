import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonnaieTest {
    Monnaie m1;
    Monnaie m2;

    @BeforeEach
    void setUp() {

        m1 = new Monnaie("10,76$");
        m2 = new Monnaie(200);
    }

    @AfterEach
    void tearDown() {
        m1 = null;
        m2 = null;
    }

    @Test
    void testCreationMonnaie(){
        assertEquals(1076,m1.cents);
        assertNotEquals(1077,m1.cents);
    }

    // Test constructeur avec String
    @Test
    void testConstructeurString() {assertEquals("10.76$", m1.toString());}

    // Test constructeur avec Cents
    @Test
    void testConstructeurCents() {assertEquals("2.00$", m2.toString());}

    // Test d'addition de deux monnaie
    @Test
    void additionnerValide() {
        assertEquals("12.76$", m1.additionner(m2).toString());
    }

    @Test
    void appliquerTauxValide() {
        assertEquals("0.50$", m2.appliquerTaux(25).toString());
    }

}