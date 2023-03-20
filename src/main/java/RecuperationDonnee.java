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
 * Cette classe permet de recuperer les donnees du fichier d'entree
 */

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RecuperationDonnee {


    /**
     * Recuperation des reclamations du client
     * @return la liste des reclamations
     */
    public static JSONArray reclamations(ArrayList<String> fichiers) throws Exception {
        return  (JSONArray) ValidationFichierEntree.lireJson(fichiers.get(0), fichiers.get(2), fichiers.get(1)).get("reclamations");
    }

    /**
     * Recuperation du dossier du client
     * @return le dossier du client
     */
    public static String dossier(ArrayList<String> fichiers) throws Exception {
        return  (String)ValidationFichierEntree.lireJson(fichiers.get(0), fichiers.get(2), fichiers.get(1)).get("dossier");
    }

    /**
     * Recuperation de l'id du client
     * @return le dossier du client
     */
    public static String client(ArrayList<String> fichiers) throws Exception {
        return  dossier(fichiers).substring(1);
    }

    /**
     * Recuperation du contrat
     * @return le contrat
     */
    public static char contrat(ArrayList<String> fichiers) throws Exception {
        return dossier(fichiers).charAt(0);
    }

    /**
     * Recuperation du mois de la reclamation
     * @return le mois
     */
    public static String mois(ArrayList<String> fichiers) throws Exception {
        return  (String) ValidationFichierEntree.lireJson(fichiers.get(0), fichiers.get(2), fichiers.get(1)).get("mois");

    }

    /**
     * Recuperation du soin
     * @return le soin
     */
    public static int soin(JSONObject reclamation) throws JSONException {
        return  Integer.parseInt(reclamation.get("soin").toString());
    }

    /**
     * Recuperation de la date
     * @return la date
     */
    public static String date(JSONObject reclamation) throws JSONException {
        return  (String) reclamation.get("date");
    }

    /**
     * Recuperation du montant
     * @return le montant
     */
    public static String montant(JSONObject reclamation) throws JSONException {
        return  (String) reclamation.get("montant");
    }


}
