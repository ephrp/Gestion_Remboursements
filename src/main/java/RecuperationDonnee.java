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

public class RecuperationDonnee {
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

    /**
     * Recuperation des reclamations du client
     * @return la liste des reclamations
     */
    public static JSONArray reclamations(ArrayList<String> fichiers) throws Exception {
        return (JSONArray) ValidationFichierEntree.lireJson(fichiers.get(0), fichiers.get(2), fichiers.get(1)).get("reclamations");
    }

    /**
     * parcourt les elements du tableau reclamation et gere les différents soins
     * @param reclamations
     * @throws IOException
     */
    public static void mettreAjourTypeSoin(JSONArray reclamations) throws IOException {
        for (int i = 0; i < reclamations.length(); i++) {
        int soin = reclamations.getJSONObject(i).getInt("soin");
        gererSoin(soin);
        }
    }

    /**
     * met à jour le nombre de fois qu'un type de soin a été effectué
     * @param soin
     * @throws IOException
     */
    private static void gererSoin(int soin) throws IOException {
        String propriete = obtenirProprieteDeSoin(soin);
        if (!propriete.isEmpty()) {
            incrementerCompteurPropriete(propriete);
            Statistiques.ecrireDansLeFichierDeStatistiques(new File(Statistiques.fichierStatistiques),Statistiques.getStats());
        }
    }

    /**
     * permet d'obtenir la propriete en fonction de la valeur du soin
     * @param soin
     * @return la propriete
     */
    private static String obtenirProprieteDeSoin(int soin){
        String propriete = "";
        switch (soin) {
                case 0 -> propriete = NB_SOIN_0;
                case 100 ->  propriete = NB_SOIN_100;
                case 150 ->  propriete =  NB_SOIN_150;
                case 175 ->  propriete = NB_SOIN_175;
                case 200 ->  propriete = NB_SOIN_200;
                case 400 ->  propriete = NB_SOIN_400;
                case 500 ->  propriete = NB_SOIN_500;
                case 600 ->  propriete = NB_SOIN_600;
                case 700 ->  propriete = NB_SOIN_700;
                default -> {
                    if (soin >= 300 && soin <= 399) {
                        propriete =  NB_SOIN_300;
                    }
                }
        }
        return propriete;
    }

    /**
     * Incremente le compteur de la propriete donnee en parametre
     * @param propriete
     */
    private static void incrementerCompteurPropriete(String propriete){
        Statistiques.getStats().addProperty(propriete, Statistiques.getStats().get(propriete).getAsInt() + 1);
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
