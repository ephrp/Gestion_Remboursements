import com.google.gson.JsonObject;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class RecuperationDonneeTest {

    private static JSONObject resultat;
    private static String fichierEntree = "src/test/resources/entreeTest.json";
    private static String fichierSortie = "src/test/resources/sortieTest.json";
    private static String fichierSchema = "src/test/resources/schemaTest.json";
    private static final String FICHIER_STATS_TEST = "src/test/resources/statistiquesTest.json";
    private final static String NB_SOIN_0 = "Nombre de soin 0";
    private final static String NB_SOIN_100 = "Nombre de soin 100";
    private final static String NB_SOIN_150 = "Nombre de soin 150";
    private final static String NB_SOIN_175 = "Nombre de soin 175";
    private final static String NB_SOIN_200 = "Nombre de soin 200";
    private final static String NB_SOIN_300 = "Nombre de soin 300-399";
    private final static String NB_SOIN_400 = "Nombre de soin 400";
    private final static String NB_SOIN_500 = "Nombre de soin 500";
    private final static String NB_SOIN_600 = "Nombre de soin 600";
    private final static String NB_SOIN_700 = "Nombre de soin 700";
    private  JSONArray reclamations;
    private ArrayList<String>fichiers = new ArrayList<>();

    private String dossier;
    private String client;
    private char contrat;
    private  String mois;
    private JSONObject reclamation;
    private  String date;
    private String montant;
    private int soin;
    JsonObject stats;
    private String statsJson = "{\n" +
            "  \"Nombre de soin 0\": 5,\n" +
            "  \"Nombre de soin 100\": 3,\n" +
            "  \"Nombre de soin 150\": 1,\n" +
            "  \"Nombre de soin 175\": 3,\n" +
            "  \"Nombre de soin 200\": 7,\n" +
            "  \"Nombre de soin 300-399\": 4,\n" +
            "  \"Nombre de soin 400\": 1,\n" +
            "  \"Nombre de soin 500\": 3,\n" +
            "  \"Nombre de soin 600\": 6,\n" +
            "  \"Nombre de soin 700\": 2,\n" +
            "  \"Nombre de reclamations valides\": 9,\n" +
            "  \"Nombre de reclamations invalides\": 3\n" +
            "}";


    @BeforeEach
    void init() {
        try {
            fichiers.add(fichierEntree);
            fichiers.add(fichierSortie);
            fichiers.add(fichierSchema);
            resultat = new JSONObject(new JSONTokener(new FileInputStream(fichierEntree)));
            reclamations = resultat.getJSONArray("reclamations");
            dossier = (String) resultat.get("dossier");
            client = dossier.substring(1);
            contrat = dossier.charAt(0);
            mois = (String) resultat.get("mois");
            reclamation = reclamations.getJSONObject(0);
            date = (String) reclamation.get("date");
            soin = (int) reclamation.get("soin");
            montant = (String) reclamation.get("montant");

            Files.write(Paths.get(FICHIER_STATS_TEST), statsJson.getBytes());
            Statistiques.fichierStatistiques = FICHIER_STATS_TEST;
            Statistiques.setStats(Statistiques.lireFichierStatistiques());
            stats = new JsonObject();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterEach
    void tearDown() {
        reclamations = null;
        dossier = null;
        client = null;
        contrat = ' ';
        mois = null;
        reclamation = null;
        date = null;
        soin = 0;
    }

    @Test
    void reclamationsTest() throws Exception {
        assertEquals(RecuperationDonnee.reclamations(fichiers).toString(), reclamations.toString());
    }

    @Test
    void dossierTest() throws Exception {
        assertNotNull(dossier);
        assertTrue(dossier.length() > 0);
        assertEquals(RecuperationDonnee.dossier(fichiers), dossier);
    }

    @Test
    void clientTest() throws Exception {
        assertNotNull(client);
        assertTrue(client.length() > 0);
        assertEquals(RecuperationDonnee.client(fichiers), client);
    }

    @Test
    void contratTest() throws Exception {
        assertEquals(RecuperationDonnee.contrat(fichiers), contrat);
    }

    @Test
    void moisTest() throws Exception {
        assertNotNull(mois);
        assertTrue(mois.length() > 0);
        assertEquals(RecuperationDonnee.mois(fichiers), mois);
    }

    @Test
    void soinTest() {
        soin = RecuperationDonnee.soin(reclamation);
        assertEquals(RecuperationDonnee.soin(reclamation), soin);
    }

    @Test
    void dateTest() {
        assertNotNull(date);
        assertTrue(date.length() > 0);
        assertEquals(RecuperationDonnee.date(reclamation), date);
    }

    @Test
    void montantTest(){
        assertNotNull(montant);
        assertTrue(montant.length() > 0);
        assertEquals(RecuperationDonnee.montant(reclamation), montant);
    }

    @Test
    void mettreAjourTypeSoinTest() throws IOException {
        stats = Statistiques.getStats();
        RecuperationDonnee.mettreAjourTypeSoin(reclamations);
        assertEquals(6, stats.getAsJsonPrimitive(NB_SOIN_0).getAsInt());
        assertEquals(4, stats.getAsJsonPrimitive(NB_SOIN_100).getAsInt());
        assertEquals(2, stats.getAsJsonPrimitive(NB_SOIN_150).getAsInt());
        assertEquals(4, stats.getAsJsonPrimitive(NB_SOIN_175).getAsInt());
        assertEquals(8, stats.getAsJsonPrimitive(NB_SOIN_200).getAsInt());
        assertEquals(5, stats.getAsJsonPrimitive(NB_SOIN_300).getAsInt());
        assertEquals(2, stats.getAsJsonPrimitive(NB_SOIN_400).getAsInt());
        assertEquals(4, stats.getAsJsonPrimitive(NB_SOIN_500).getAsInt());
        assertEquals(7, stats.getAsJsonPrimitive(NB_SOIN_600).getAsInt());
        assertEquals(3, stats.getAsJsonPrimitive(NB_SOIN_700).getAsInt());
    }
}