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
 * Hosni Abdelkrim, HOSA13119508
 */


/**
 * Cette classe permet de recuperer les donnees du fichier d'entree
 */

import org.json.JSONArray;
import org.json.JSONObject;

public class RecuperationDonnee {
    static JSONObject object;

    static {
        try {
            object = LectureFichierJson.lireJson();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Recuperation des reclamations du client
     * @return la liste des reclamations
     */
    public static JSONArray reclamations(){
        return  (JSONArray) object.get("reclamations");
    }

    /**
     * Recuperation de l'id du client
     * @return l'id du client
     */
    public static String client(){
        return  (String) object.get("client");
    }

    /**
     * Recuperation du contrat
     * @return le contrat
     */
    public static String contrat(){
        return (String) object.get("contrat");
    }

    /**
     * Recuperation du mois de la reclamation
     * @return le mois
     */
    public static String mois(){
        return  (String) object.get("mois");

    }

    /**
     * Recuperation du soin
     * @return le soin
     */
    public static int soin(JSONObject reclamation){
        return  Integer.parseInt(reclamation.get("soin").toString());
    }

    /**
     * Recuperation de la date
     * @return la date
     */
    public static String date(JSONObject reclamation){
        return  (String) reclamation.get("date");
    }

    /**
     * Recuperation du montant
     * @return le montant
     */
    public static String montant(JSONObject reclamation){
        return  (String) reclamation.get("montant");
    }


}
