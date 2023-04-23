import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ReclamationsTest {

    private static ArrayList<DonneesTabReclamations> reclamations;
    private static Reclamations obj;

    @BeforeAll
    static void setUp() {
        reclamations = new ArrayList<>();
        reclamations.add(new DonneesTabReclamations(301, "2022-01-01", new Monnaie("1200")));
        reclamations.add(new DonneesTabReclamations(100, "2022-01-01", new Monnaie("1500")));
        obj = new Reclamations("A123456", "2022-01", reclamations);
    }

    @Test
    void testCreerRemboursements() {
        obj.creerRemboursements();
        Assertions.assertEquals(2, obj.remboursements.size());
    }

    @Test
    void testObtenirRemboursementDeJson() {
        Monnaie remboursement = obj.obtenirRemboursementDeJson(reclamations.get(0), "300-399");
        Assertions.assertEquals("0.00$", String.valueOf(remboursement));
    }

    @Test
    void testCalculerRemboursement() {
        Monnaie montant = new Monnaie("1000");
        Monnaie remboursementMax = new Monnaie("500");
        Monnaie remboursement = obj.calculerRemboursement(montant, 50, remboursementMax);
        Assertions.assertEquals("500.00$", String.valueOf(remboursement));

        remboursementMax = new Monnaie("1000");
        remboursement = obj.calculerRemboursement(montant, 70, remboursementMax);
        Assertions.assertEquals("700.00$", String.valueOf(remboursement));
    }

}