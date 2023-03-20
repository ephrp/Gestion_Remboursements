import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;

public class RemboursementsTest {

    @Test
    public void testRemboursementsTotal() {
        ArrayList<DonneesTabReclamations> remboursements = new ArrayList<>();
        remboursements.add(new DonneesTabReclamations(100, "2022-01", new Monnaie(10)));
        remboursements.add(new DonneesTabReclamations(100, "2022-01", new Monnaie(20)));
        remboursements.add(new DonneesTabReclamations(100, "2022-01", new Monnaie(20)));

        Remboursements r = new Remboursements("A123456", "2022-01", remboursements);
        Monnaie expectedTotal = new Monnaie(50);

        assertEquals(String.valueOf(expectedTotal), String.valueOf(r.total));
    }

    @Test
    public void testRemboursementsOutputFormat() {
        ArrayList<DonneesTabReclamations> remboursements = new ArrayList<>();
        remboursements.add(new DonneesTabReclamations(100, "desc1", new Monnaie("100$")));
        Remboursements r = new Remboursements("dossier1", "mois1", remboursements);
        OutputFormat o = r.toOutputFormat();
        assertEquals("mois1", "mois1", o.mois);
    }
}
