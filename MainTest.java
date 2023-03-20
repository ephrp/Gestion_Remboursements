import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;


public class MainTest {
            @Test
            public void testMain() throws FileNotFoundException {
                String[] args = new String[]{"fichier_entree.json", "fichier_sortie.json", "fichier_schema.json"};

                // Vérifie si l'exception est bien levée lorsque les arguments sont invalides
                assertThrows(Exception.class, () -> Main.main(new String[]{"fichier_entree.txt", "fichier_sortie.json", "fichier_schema.json"}));
                assertThrows(Exception.class, () -> Main.main(new String[]{"fichier_entree.json", "fichier_sortie.txt", "fichier_schema.json"}));
                assertThrows(Exception.class, () -> Main.main(new String[]{"fichier_entree.json", "fichier_sortie.json", "fichier_schema.txt"}));
                assertDoesNotThrow(() -> Main.main(args));

                // Vérifie si le fichier de sortie est bien créé
                File fichierSortie = new File(args[1]);
                assertTrue(fichierSortie.exists());

                // Vérifie si le contenu du fichier de sortie est conforme
                JSONObject contenuSortie = new JSONObject(new JSONTokener(new FileInputStream(fichierSortie)));
                //JsonObject contenuSortie = new FileReader(fichierSortie).getAsJsonObject();
                assertNotNull(contenuSortie.get("remboursements"));
            }
}

