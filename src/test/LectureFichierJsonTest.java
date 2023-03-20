import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.*;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;
public class LectureFichierJsonTest {

    private static JSONObject fichierValide;
    private static JSONObject fichierDonneeCalcul;
    private static String fichierEntree;
    private static String fichierAbsent;
    private static String fichierCalcul;
    @BeforeAll
    static void init() {
        try {

            fichierEntree = "fichierEntree.json";
            fichierValide = new JSONObject(new JSONTokener(new FileInputStream(fichierEntree)));
            fichierCalcul = "DonneeCalcul.json";
            fichierAbsent = "Absent.json";
            fichierDonneeCalcul = new JSONObject(new JSONTokener(new FileInputStream(fichierCalcul)));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    @DisplayName("Test la lecture du fichier d'entrée")
    void testLireFichierD_Entree() throws Exception {
        JSONObject resultat = LectureFichierJson.lireFichierD_Entree(fichierEntree);
        assertNotNull(resultat);
        assertEquals(fichierValide.toString(), resultat.toString());
    }

    @Test
    @DisplayName("Test de la lecture du fichier d'entrée avec un fichier absent ")
    public void testLireFichierD_EntreeIAbsent(){
        assertThrows(FileNotFoundException.class, () -> {
            LectureFichierJson.lireFichierD_Entree(fichierAbsent);
        });
    }

    @Test
    @DisplayName("Test la lecture du fichier json qui contient les donnees du calcul")
    void testLectureFichierDonneeCalcul() throws Exception {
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
