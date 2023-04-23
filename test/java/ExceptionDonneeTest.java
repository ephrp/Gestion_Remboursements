import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class ExceptionDonneeTest {

    private static String fichierSortie = "src/test/resources/sortieTest.json";
    private static String fichierSchema = "src/test/resources/schemaTest.json";
    private static String FICHIER_STATS_TEST_JSON = "src/test/resources/statsTest.json";
    private ArrayList<String>fichiers = new ArrayList<>();

    @BeforeEach
    void init() {
        Statistiques.fichierStatistiques = FICHIER_STATS_TEST_JSON;
        String fichierEntree = "src/test/resources/entreeTest.json";
        fichiers.add(fichierEntree);
        fichiers.add(fichierSortie);
        fichiers.add(fichierSchema);
    }

    @Test
    void estInvalideDossier() {
        assertThrows(IOException.class, () -> ValidationDonnee.validerContrat('Z', fichierSortie));
    }

    @Test
    void estInvalideMois() {
        assertThrows(IOException.class, () -> ValidationDonnee.validerMois("2023-13", fichierSortie));
    }

    @Test
    void estInvalideSoin() {
        assertThrows(IOException.class, ()-> ValidationDonnee.validerSoin(4, fichierSortie));
    }

    @Test
    void estInvalideDateSoin() {
        assertThrows(IOException.class, ()-> ValidationDonnee.validerDateSoin("2023-02-31", fichierSortie));
    }

    @Test
    void estInvalideMontant() {
        assertThrows(IOException.class, ()-> ValidationDonnee.validerMontant("25.00", fichierSortie));
    }

    @Test
    void estInvalideDateReclamation() {
        assertThrows(IOException.class, ()-> CreationObjetReclamations.reclamations("2024-01", fichiers));
    }

    @Test
    void champDossierManquant() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererDossierManquant("dossier", fichierSortie));
    }

    @Test
    void champMoisManquant() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererMoisManquant("mois", fichierSortie));
    }

    @Test
    void champReclamationsManquant() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererReclamations("reclamations", fichiers));
    }

    @Test
    void champMontantManquant() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererMontantManquant("montant 1", fichiers));
    }

    @Test
    void champDateManquant() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererDateManquant("date 2", fichiers));
    }

    @Test
    void champSoinManquant() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererSoinManquant("soin 3", fichierSortie));
    }

    @Test
    void champSupplementaire() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererCleSupplementaire("[Sous]", fichiers));
    }

    @Test
    void testChampSupplementaireReclamation() {
        assertThrows(IOException.class, ()-> ValidationFichierEntree.gererCleSupplementaireReclamation("key reclamations contains extraneous key in object 1",
                "[Sous]",fichiers));
    }
}