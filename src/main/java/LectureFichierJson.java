/**
 * Université du Québec à Montréal (UQAM) - INF2050 - Groupe 20 - Hiver 2023 - Équipe 20
 *
 * Projet de session
 *
 * 10/02/2023
 *
 * Deffo Nkongpide Dylane Sanderson, DEFD22059908
 * DEM Alpha Issiaga, DEMA06129900
 * Mbelou Ephraim Bignoza, MBEB92300200
 * OGUNA Chukwudi Antonio, OGUC74290400
 */



/**
 *Cette classe permet de lire les fichiers json
 */

import org.json.JSONException;
import org.json.JSONTokener;
import org.json.JSONObject;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LectureFichierJson {
    public final static String FICHIER_DONNEE_CALCUL = "DonneeCalcul.json";
    public final static String MSG_ERR_CHEM_FIC_ENTREE = "Le chemin vers le fichier d'entree est incorrect";
    public final static String MSG_ERR_FIC_CALCUL_JSON = "Le fichier json contenant les donnees du calcul est manquant";
    public final static String FICHIER_INVALIDE_JSON = "Le fichier json est invalide";

    /**
     * Cette methode permet de lire le fichier d'entree
     * @return le fichier d'entree en objet json
     * @throws FileNotFoundException
     */
    public static JSONObject lireFichierD_Entree (String fichierEntree) throws Exception {
        try {
            JSONTokener fichierD_Entree = new JSONTokener(new FileInputStream(fichierEntree));
            return new JSONObject(fichierD_Entree);
        }catch (FileNotFoundException e){
            System.err.println(MSG_ERR_CHEM_FIC_ENTREE);
            throw new FileNotFoundException();
        }catch (JSONException ex){
            System.err.println(FICHIER_INVALIDE_JSON);
            throw new JSONException(ex);
        }
    }
    /**
     * Cette methode permet de lire le fichier json qui contient les donnee du calcul
     * @return l'objet json qui contient les donnees du calcul
     * @throws Exception
     */
    public static JSONObject lectureFichierDonneeCalcul(String fichierDonneeCalcul) throws Exception {
            try {
                JSONTokener lectureFichier = new JSONTokener(new FileInputStream(fichierDonneeCalcul));
                return new JSONObject(lectureFichier);
            } catch (FileNotFoundException e) {
                System.err.println(MSG_ERR_FIC_CALCUL_JSON);
                throw new FileNotFoundException();
            }
    }
}
