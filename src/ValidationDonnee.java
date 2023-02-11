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
 * Cette classe permet de valider les donnees
 */

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ValidationDonnee {

    final static String FORMAT_DATE = "yyyy-MM-dd";
    final static String FORMAT_MOIS_ANNEE = "yyyy-MM";

    /**
     * Cette méthode vérifie si le caractère est numérique
     * @param c le caractère saisit
     * @return un booléen
     */
    public static boolean estUnChiffre(char c){
        return ((int)c >= 48 && (int)c <= 57);
    }

    /**
     * Cette methode verifie le nombre de charactere de l'id du client
     * @return un booleen
     */
    public static boolean nbreCharClient(String client){
        return client.length() == 6;
    }

    /**
     * Cette methode vérifie si le numéro de client n'est composé que de chiffres
     * @return un booleen.
     */

    //a completer
    public static boolean validerCharClient(String client){
        for (int i = 0; i < client.length(); i++) {
            if (!estUnChiffre(client.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    /**
     * Cette methode vérifie si le numéro de client est composé de 6 chiffres
     * @return un booleen.
     */
    public static boolean validerClient(String client) throws Exception {
        if (nbreCharClient(client) && validerCharClient(client)){
            return true;
        }
        throw ExceptionDonnee.donneesInvalides();
    }


    /**
     * Cette méthode vérifie si le contrat est une lettre A, B, C, ou D.
     * @return un booléen
     */
    public static boolean validerContrat(String contrat) throws Exception {
        if (contrat.length() != 1) throw ExceptionDonnee.donneesInvalides();
        if ((contrat.charAt(0) >= 'A' && contrat.charAt(0) <= 'D')){
            return true;
        }
        throw ExceptionDonnee.donneesInvalides();
    }


    /**
     * Cette methode valide le mois du contrat
     * @return un booleen
     */
    public static boolean validerMois(String mois) throws Exception {
        try {
            DateFormat df = new SimpleDateFormat(FORMAT_MOIS_ANNEE);
            df.setLenient(false);
            df.parse(mois);
            return true;
        } catch (ParseException e) {
            throw ExceptionDonnee.donneesInvalides();
        }
    }
    /**
     * Cette methode valide le soin
     * @return un booleen
     */
    public static boolean validerSoin(int soin) throws Exception {
        if (soin == 0 || soin == 100 || soin == 200 || (soin >= 300 && soin <=400) || soin == 500 || soin == 600 || soin == 700){
            return true;
        }
        throw ExceptionDonnee.donneesInvalides();
    }

    /**
     * Cette methode verifie la date du soin
     * @return booleen
     */
    public static boolean validerDateSoin(String date) throws Exception {
        try {
            DateFormat df = new SimpleDateFormat(FORMAT_DATE);
            df.setLenient(false);
            df.parse(date);
            return true;
        } catch (ParseException e) {
            throw ExceptionDonnee.donneesInvalides();
        }
    }

    /**
     * Cette methode verifie si les characteres du montant sont bien des chiffres
     * @return un booleen
     */
    public static boolean validerCharMontant(String montant){
        String montantSansPoint = montant.replace(".", "");
        for (int i = 0; i < montantSansPoint.length() - 1; i++) {
            if (!estUnChiffre(montantSansPoint.charAt(i))) return false;
        }
        return true;
    }

    /**
     * Cette methode valide le montant
     * @return un booleen
     */
    public static boolean validerMontant(String montant) throws Exception {
        if (montant.indexOf('$') == montant.length() - 1 && validerCharMontant(montant)){
            return true;
        }
        throw ExceptionDonnee.donneesInvalides();
    }
}
