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
 *Cette classe permet d'ecrire dans le fichier de sortie les informations liees au remboursement
 */

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;

public class Reclamations {
    String dossier ;
    String mois ;
    ArrayList<DonneesTabReclamations> reclamations ;
    ArrayList<DonneesTabReclamations> remboursements ;
    static JSONObject DonneeCalcul;

    static {
        try {
            DonneeCalcul = LectureFichierJson.lectureFichierDonneeCalcul(LectureFichierJson.FICHIER_DONNEE_CALCUL);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Reclamations(String dossier, String mois, ArrayList<DonneesTabReclamations> reclamations) {
        this.dossier = dossier;
        this.mois = mois;
        this.reclamations = reclamations;
        this.remboursements = new ArrayList<>();
    }

    /**
     * Cette methode permet d'ajouter le remboursement calcule à la liste de remboursement
     */
    public void creerRemboursements() throws JSONException {
        for(DonneesTabReclamations reclamation : reclamations){
            String varSoin =  (reclamation.soin >= 300 && reclamation.soin <= 399) ? "300-399" : reclamation.soin + "";
            Monnaie remboursement = obtenirRemboursementDeJson(reclamation, varSoin);
            this.remboursements.add(new DonneesTabReclamations(reclamation.soin, reclamation.date, remboursement));
        }
    }

    /**
     * Cette methode permet de calculer la valeur du remboursement
     * @return le montant du remboursement
     */
    public Monnaie obtenirRemboursementDeJson(DonneesTabReclamations reclamation, String varSoin) throws JSONException {
        JSONObject detailsSoin = (JSONObject) ((JSONObject) DonneeCalcul.get(String.valueOf(this.dossier.charAt(0)))).get(varSoin);
        int pourcentage = (int)detailsSoin.get("pourcentage");
        Monnaie montantMax = new Monnaie(detailsSoin.get("montantMax").toString());
        Monnaie montant = reclamation.montant;
        Monnaie remboursement = calculerRemboursement(montant, pourcentage, montantMax);
        double tmp = (double)((montantMax.cents > 0) ? montantMax.cents - remboursement.cents : montantMax.cents) / 100;

        BigDecimal newMontantMax = BigDecimal.valueOf(tmp);
        detailsSoin.put("montantMax", newMontantMax);
        return remboursement;
    }

    /**
     * Cette methode calcule le remboursement
     *
     */
    static Monnaie calculerRemboursement(Monnaie montant, int pourcentage, Monnaie remboursementMax) {
        Monnaie remboursement = montant.appliquerTaux(pourcentage);
        return (remboursementMax.cents == -100) ? remboursement : new Monnaie(Math.min(remboursement.cents, remboursementMax.cents));
    }

    /**
     * cette methode ecris dans le fichier de sortie les informations lies au remboursement
     */
    public void ecrireContratRemboursement(String fichierSortie) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(fichierSortie);
        Remboursements contrat = new Remboursements(dossier, mois, remboursements);
        String stringContract = new GsonBuilder().setPrettyPrinting().create().toJson(contrat.toOutputFormat());
        pw.write(stringContract);
        pw.flush();
        pw.close();
    }

}
