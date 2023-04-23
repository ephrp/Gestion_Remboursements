import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class LectureFichierJsonTest {
    private static JSONObject fichierValide;
    private static JSONObject fichierDonneeCalcul;
    private static String fichierEntree;
    private static String fichierAbsent;
    private static String fichierCalcul;
    private static String fichierJsonIncorrect;
    private static String FICHIER_STATS_TEST_JSON = "src/test/resources/statsTest.json";
    @BeforeAll
    static void init() {
        try {
            Statistiques.fichierStatistiques = FICHIER_STATS_TEST_JSON;
            fichierEntree ="src/test/resources/entreeTest.json";
            fichierValide = new JSONObject(new JSONTokener(new FileInputStream(fichierEntree)));
            fichierCalcul = "src/test/resources/donneeCalculTest.json";
            fichierAbsent = "Absent.json";
            fichierJsonIncorrect = "src/test/resources/fichierIncorrectTest.json";

            fichierDonneeCalcul = new JSONObject(new JSONTokener(new FileInputStream(fichierCalcul)));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    @DisplayName("Test la lecture du fichier d'entrée")
    void testlireFichierD_Entree() throws Exception {
        JSONObject resultat = LectureFichierJson.lireFichierD_Entree(fichierEntree);
        assertNotNull(resultat);
        assertEquals(fichierValide.toString(), resultat.toString());
    }

    @Test
    @DisplayName("Test de la lecture du fichier d'entree absent ")
    public void testLireFichierD_EntreeAbsent() {
        assertThrows(FileNotFoundException.class, ()-> {
            LectureFichierJson.lireFichierD_Entree(fichierAbsent);
        });
    }

    @Test
    @DisplayName("Test de la lecture d'un fichier json incorrect")
    public void testLireFichierD_EntreeIncorrect(){
        assertThrows(JSONException.class, ()-> {
            LectureFichierJson.lireFichierD_Entree(fichierJsonIncorrect);
        });
    }

    @Test
    @DisplayName("Test la lecture du fichier json qui contient les donnees du calcul")
    void lectureFichierDonneeCalcul() throws Exception {
        JSONObject resultat = LectureFichierJson.lectureFichierDonneeCalcul(fichierCalcul);
        assertNotNull(resultat);
        assertEquals(fichierDonneeCalcul.toString(), resultat.toString());
    }

    @Test
    @DisplayName("Test la lecture du fichier json qui contient les donnees du calcul et qui est manquant")
    public void testLectureFichierDonneeCalculManquant(){
        assertThrows(FileNotFoundException.class, () -> {
            LectureFichierJson.lectureFichierDonneeCalcul(fichierAbsent);
        });
    }
}