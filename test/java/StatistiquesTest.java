import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

class StatistiquesTest {
    private static final String FICHIER_STATS_TEST_JSON = "src/test/resources/fichierStatsTest.json";
    private static final String NB_RECLAMATIONS_VALIDES = "Nombre de reclamations valides";
    private static final String NB_RECLAMATIONS_INVALIDES = "Nombre de reclamations invalides";
    private static final String[] CLES_SOINS = {"Nombre de soin 0", "Nombre de soin 100", "Nombre de soin 150", "Nombre de soin 175","Nombre de soin 200",
            "Nombre de soin 300-399", "Nombre de soin 400", "Nombre de soin 500", "Nombre de soin 600", "Nombre de soin 700"};

    private  JsonObject stats;
    private final String statsJson = "{\n" +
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
            "}\n";
    @BeforeEach
    void init() throws IOException {
        Files.write(Paths.get(FICHIER_STATS_TEST_JSON), statsJson.getBytes());
        Statistiques.fichierStatistiques = FICHIER_STATS_TEST_JSON;
        Statistiques.setStats(Statistiques.lireFichierStatistiques());
        stats = new JsonObject();

    }

    @Test
    void testCreerStatistiquesParDefaut(){
        Statistiques.creerStatistiquesParDefaut(stats);
        assertTrue(stats.has(NB_RECLAMATIONS_VALIDES));
        assertEquals(0, stats.get(NB_RECLAMATIONS_VALIDES).getAsInt());
        assertTrue(stats.has(NB_RECLAMATIONS_INVALIDES));
        assertEquals(0, stats.get(NB_RECLAMATIONS_INVALIDES).getAsInt());
        for (String cle : CLES_SOINS) {
            assertTrue(stats.has(cle));
            assertEquals(0, stats.get(cle).getAsInt());
        }
    }

    @Test
    void testReinitialiserStatistiques() throws IOException {
        Statistiques.reinitialiserStatistiques(FICHIER_STATS_TEST_JSON);
        FileReader fichierInitialise = new FileReader(FICHIER_STATS_TEST_JSON);
        JsonElement jsonElement = JsonParser.parseReader(fichierInitialise);
        JsonObject stats = jsonElement.getAsJsonObject();

        assertEquals(0, stats.get(NB_RECLAMATIONS_VALIDES).getAsInt());
        assertEquals(0, stats.get(NB_RECLAMATIONS_INVALIDES).getAsInt());
        for (String cle : CLES_SOINS) {
            assertEquals(0, stats.get(cle).getAsInt());
        }
    }

    @Test
    void testIncrementerCompteurPropriete(){
        Statistiques.incrementerCompteurPropriete(NB_RECLAMATIONS_VALIDES);
        stats = Statistiques.getStats();
        assertEquals(10, stats.get(NB_RECLAMATIONS_VALIDES).getAsInt());
    }
    @Test
    void testAfficherStatistiques(){
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Statistiques.afficherStatistiques(FICHIER_STATS_TEST_JSON);
        assertEquals(statsJson, outContent.toString().replace("\r", ""));
    }

   @Test
    void testMettreAjourReclamationInvalide() throws IOException {
       stats = Statistiques.getStats();
       Statistiques.mettreAjourReclamationInvalide(FICHIER_STATS_TEST_JSON);
       assertEquals(4, stats.get(NB_RECLAMATIONS_INVALIDES).getAsInt());
   }

    @Test
    void testMettreAjourReclamationValide() throws IOException {
        stats = Statistiques.getStats();
        Statistiques.mettreAjourReclamationValide(FICHIER_STATS_TEST_JSON);
        assertEquals(10, stats.get(NB_RECLAMATIONS_VALIDES).getAsInt());
    }

}