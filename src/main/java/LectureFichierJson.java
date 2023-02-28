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
 *Cette classe permet de lire les fichiers json et de valider le fichier d'entree
 */
import org.everit.json.schema.Schema;
import org.everit.json.schema.ValidationException;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONException;
import org.json.JSONTokener;
import org.json.JSONObject;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LectureFichierJson {
    public static String fichierEntree;
    public static String fichierSortie;
    public final static String FICHIER_DONNEE_CALCUL = "DonneeCalcul.json";
    public final static String FICHIER_DU_SCHEMA = "schema.json";
    public final static String MSG_ARG_INVALIDE = "Argument(s) recu(s) en parametre invalide(s)";
    public final static String MSG_ERR_CHEM_FIC_ENTREE = "Le chemin vers le fichier d'entree est incorrect";
    public final static String MSG_ERR_FIC_COMP_JSON = "Le fichier json de comparaison est manquant";
    public final static String MSG_ERR_FIC_CALCUL_JSON = "Le fichier json contenant les donnees du calcul est manquant";
    public final static String MSG_ERR_FIC_ENTREE = "Le fichier json recu en parametre est incorrect";

    /**
     * Cette methode permet de lire le fichier d'entree
     * @return le fichier d'entree en objet json
     * @throws FileNotFoundException
     */
    public static JSONObject lireFichierD_Entree() throws Exception {
        try {
            JSONTokener fichierD_Entree = new JSONTokener(new FileInputStream(fichierEntree));
            return new JSONObject(fichierD_Entree);
        }catch (FileNotFoundException e){
            throw ExceptionFichier.messageErreur(MSG_ERR_CHEM_FIC_ENTREE);
        }
    }

    /**
     * Cette methode permet de charger le fichier schema.json qui servira de comparaison avec le fichier d'entree
     * @return le fichier de comparaison en objet json
     * @throws FileNotFoundException
     */
    public static JSONObject chargerFichierComparaison() throws Exception {
        try {
            JSONTokener fichierSchema = new JSONTokener(new FileInputStream(FICHIER_DU_SCHEMA));
            return new JSONObject(fichierSchema);
        }catch (FileNotFoundException e){
            throw ExceptionFichier.messageErreur(MSG_ERR_FIC_COMP_JSON);
        }
    }

    /**
     * Cette methode permet de valider le fichier d'entree
     * @return le fichier d'entree valide
     * @throws Exception
     */
    public static JSONObject lireJson() throws Exception {
        try {
            Schema Valideur = SchemaLoader.load(chargerFichierComparaison());
            Valideur.validate(lireFichierD_Entree());
            return lireFichierD_Entree();
        } catch (ValidationException | JSONException e) {
            throw ExceptionFichier.messageErreur(MSG_ERR_FIC_ENTREE);
        }
    }

    /**
     * Cette methode permet de lire le fichier json qui contient les donnee du calcul
     * @return l'objet json qui contient les donnees du calcul
     * @throws Exception
     */
    public static JSONObject lectureFichierDonneeCalcul() throws Exception {
            try {
                JSONTokener lectureFichier = new JSONTokener(new FileInputStream(FICHIER_DONNEE_CALCUL));
                return new JSONObject(lectureFichier);
            } catch (FileNotFoundException | JSONException e) {
                throw ExceptionFichier.messageErreur(MSG_ERR_FIC_CALCUL_JSON);
            }
    }
}
