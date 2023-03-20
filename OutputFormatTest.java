import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;

public class OutputFormatTest {

    @Test
    public void testOutputFormat() {
        String dossier = "123456";
        String mois = "01/2023";
        ArrayList<DonneesTabReclamations> remboursements = new ArrayList<>();
        remboursements.add(new DonneesTabReclamations(100, "01/01/2023", new Monnaie((int) 50.00)));
        remboursements.add(new DonneesTabReclamations(200, "02/01/2023", new Monnaie((int) 100.00)));
        String total = "150.00";
        OutputFormat outputFormat = new OutputFormat(dossier, mois, remboursements, total);
        assertEquals(dossier, outputFormat.dossier);
        assertEquals(mois, outputFormat.mois);
        assertEquals(total, outputFormat.total);
        assertEquals(2, outputFormat.remboursements.size());
    }

}
