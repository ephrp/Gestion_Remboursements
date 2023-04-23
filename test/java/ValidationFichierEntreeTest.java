import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationFichierEntreeTest {

    private static JSONObject ObjetFichierEntreeValide;

    private static JSONObject objetSchema;
    private static final String FICHIER_ENTREE = "src/test/resources/entreeTest.json";
    private static final String FICHIER_ABSENT = "Absent.json";
    private static final String FICHIER_SORTIE = "src/test/resources/sortieTest.json";

    private static final String SCHEMA_JSON = "src/test/resources/schemaTest.json";
    private static final String SCHEMA_INVALIDE_JSON = "src/test/resources/schemaInvalideTest.json";
    private static final String RECLAMATION_MANQUANT_JSON = "src/test/resources/reclamationManquanteTest.json";
    private static final String FICHIER_DOSSIER_MANQUANT_JSON = "src/test/resources/dossierManquantTest.json";
    private static final String FICHIER_MOIS_MANQUANT_JSON = "src/test/resources/moisManquantTest.json";
    private static final String FICHIER_MONTANT_MANQUANT_JSON = "src/test/resources/montantManquantTest.json";
    private static final String FICHIER_DATE_MANQUANT_JSON = "src/test/resources/dateManquanteTest.json";
    private static final String FICHIER_SOIN_MANQUANT_JSON = "src/test/resources/soinManquant.json";
    private static final String FICHIER_CHAMP_SUPLEMENTAIRE_RECLAMATION_JSON = "src/test/resources/champSuplementaireReclamationTest.json";
    private static String FICHIER_STATS_TEST_JSON = "src/test/resources/statsTest.json";


    @BeforeEach
    void init() {
        try {
            Statistiques.fichierStatistiques = FICHIER_STATS_TEST_JSON;
            ObjetFichierEntreeValide = new JSONObject(new JSONTokener(new FileInputStream(FICHIER_ENTREE)));
            objetSchema = new JSONObject(new JSONTokener(new FileInputStream(SCHEMA_JSON)));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    @DisplayName("Test avec fichier schema valide")
    void testChargerFichierComparaisonValide() throws Exception {
        assertEquals(objetSchema.toString(),ValidationFichierEntree.chargerFichierComparaison(SCHEMA_JSON).toString());
    }

    @Test
    @DisplayName("Test avec fichier schema absent")
    public void testChargerFichierComparaisonAbsent(){
        assertThrows(FileNotFoundException.class,()-> ValidationFichierEntree.chargerFichierComparaison(FICHIER_ABSENT));
    }

    @Test
    @DisplayName("Test avec fichier schema absent")
    public void testChargerFichierComparaisonInvalide(){
        assertThrows(JSONException.class,()-> ValidationFichierEntree.chargerFichierComparaison(SCHEMA_INVALIDE_JSON));
    }

    @Test
    @DisplayName("Test avec fichier JSON valide")
    void testLireJson() throws Exception {
        assertEquals(ObjetFichierEntreeValide.toString(), ValidationFichierEntree.lireJson(FICHIER_ENTREE, SCHEMA_JSON, FICHIER_SORTIE).toString());
    }

    @Test
    @DisplayName("Test avec fichier entree invalide")
    void testLireJsonInvalide() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_SOIN_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));

    }

    @Test
    void testGererDossierManquant() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_DOSSIER_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }

    @Test
    void testGererMoisManquant() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_MOIS_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }

    @Test
    void testGererReclamationsManquant() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(RECLAMATION_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }

    @Test
    void testGererMontantManquant() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_MONTANT_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }

    @Test
    public void testGererDateManquant() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_DATE_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }

    @Test
    public void testGererSoinManquant() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_SOIN_MANQUANT_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }

    @Test
    public void testGererChampSupplementaireReclamation() {
        assertThrows(IOException.class,()-> ValidationFichierEntree.lireJson(FICHIER_CHAMP_SUPLEMENTAIRE_RECLAMATION_JSON, SCHEMA_JSON, FICHIER_SORTIE));
    }
}