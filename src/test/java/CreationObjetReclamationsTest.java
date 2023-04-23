import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CreationObjetReclamationsTest {

    private static JSONObject resultat;
    private static String fichierEntree = "src/test/resources/entreeTest.json";
    private static String fichierSortie = "src/test/resources/sortieTest.json";
    private static String fichierSchema = "src/test/resources/schemaTest.json";
    private static String FICHIER_STATS_TEST_JSON = "src/test/resources/statsTest.json";
    private  JSONArray reclamations;
    private ArrayList<String>fichiers = new ArrayList<>();

    private String dossier;
    private  String mois;
    private JSONObject reclamation;

    @BeforeEach
    void init() {
        try {
            Statistiques.fichierStatistiques = FICHIER_STATS_TEST_JSON;
            fichiers.add(fichierEntree);
            fichiers.add(fichierSortie);
            fichiers.add(fichierSchema);
            resultat = new JSONObject(new JSONTokener(new FileInputStream(fichierEntree)));
            reclamations = resultat.getJSONArray("reclamations");
            dossier = (String) resultat.get("dossier");
            mois = (String) resultat.get("mois");
            reclamation = reclamations.getJSONObject(0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterEach
    void tearDown() {
        reclamations = null;
    }

    @Test
    void testInitialiserObjetDonneesTabReclamations() throws Exception {
        DonneesTabReclamations donneesTabReclamations = CreationObjetReclamations.initialiserObjetDonneesTabReclamations(reclamation,fichierSortie);
        assertEquals(reclamation.get("soin"), donneesTabReclamations.soin);
        assertEquals(reclamation.get("date").toString(), donneesTabReclamations.date);
        assertEquals(new Monnaie((String) reclamation.get("montant")).toString(), donneesTabReclamations.montant.toString());
    }

    @Test
    @DisplayName("Test avec reclamation invalide")
    void testReclamationsInvalide() {
        assertThrows(IOException.class,()-> {
            CreationObjetReclamations.reclamations("2023-01", fichiers);
        });
    }

    @Test
    void testInitialiserObjetReclamations() throws Exception {
        Reclamations reclamationsObj = CreationObjetReclamations.initialiserObjetReclamations(fichiers);
        assertEquals(dossier, reclamationsObj.dossier);
        assertEquals(mois, reclamationsObj.mois);
    }

    @Test
    void testCreerFichierRemboursement() throws Exception {
        CreationObjetReclamations.creerFichierRemboursement(fichierEntree, fichierSortie, fichierSchema);
        File fichierRemboursement = new File(fichierSortie);
        assertTrue(fichierRemboursement.exists());
    }
}