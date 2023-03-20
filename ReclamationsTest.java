import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class ReclamationsTest {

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
    void testCreerRemboursements() throws Exception {
        obj.creerRemboursements();
        Assertions.assertEquals(2, obj.remboursements.size());
        Assertions.assertEquals("0.00$", String.valueOf(obj.remboursements.get(0).montant));
        Assertions.assertEquals("525.00$", String.valueOf(obj.remboursements.get(1).montant));
    }

    @Test
    void testObtenirRemboursementDeJson() throws Exception {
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
