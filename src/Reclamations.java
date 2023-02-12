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

import com.google.gson.GsonBuilder;
import org.json.JSONObject;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;

public class Reclamations {
    String client ;
    String mois ;
    String contrat;
    ArrayList<DonneesTabReclamations> reclamations ;
    ArrayList<DonneesTabReclamations> remboursements ;
    static JSONObject DonneeCalcul;

    static {
        try {
            DonneeCalcul = LectureFichierJson.lectureFichierDonneeCalcul();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Reclamations(String client, String contrat, String mois, ArrayList<DonneesTabReclamations> reclamations) {
        this.client = client;
        this.mois = mois;
        this.contrat = contrat;
        this.reclamations = reclamations;
        this.remboursements = new ArrayList<>();
    }

    /**
     * Cette methode permet d'ajouter le remboursement calcule à la liste de remboursement
     */
    public void creerRemboursements() {
        for(DonneesTabReclamations reclamation : reclamations){
            String varSoin =  (reclamation.soin >= 300 && reclamation.soin <= 399) ? "300-399" : reclamation.soin + "";
            double remboursement = obtenirRemboursementDeJson(reclamation, varSoin);
            this.remboursements.add(new DonneesTabReclamations(reclamation.soin, reclamation.date, remboursement));
        }
    }

    /**
     * Cette methode permet de calculer la valeur du remboursement
     * @return le montant du remboursement
     */
    private double obtenirRemboursementDeJson(DonneesTabReclamations reclamation, String varSoin) {
        JSONObject detailsSoin = (JSONObject) ((JSONObject) DonneeCalcul.get(this.contrat)).get(varSoin);
        double pourcentage = ((BigDecimal) detailsSoin.get("pourcentage")).doubleValue();
        double montantMax = ((BigDecimal) detailsSoin.get("montantMax")).doubleValue();
        double montant = Double.parseDouble(reclamation.montant.replace("$", "").replace(",","."));
        double remboursement = calculerRemboursement(montant, pourcentage, montantMax);
        BigDecimal newMontantMax = BigDecimal.valueOf((montantMax > 0) ? montantMax - remboursement : montantMax);
        detailsSoin.put("montantMax", newMontantMax);
        return remboursement;
    }

    /**
     * Cette methode calcule le remboursement
     *
     */
    private double calculerRemboursement(double montant, double pourcentage, double remboursementMax) {
        return (remboursementMax == -1) ? montant * pourcentage : Math.min(montant * pourcentage, remboursementMax);
    }

    /**
     * cette methode ecris dans le fichier de sortie les informations lies au remboursement
     */
    public void ecrireContratRemboursement() throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(LectureFichierJson.fichierSortie);
        Remboursements contrat = new Remboursements(client, this.contrat, mois, remboursements);
        String stringContract = new GsonBuilder().setPrettyPrinting().create().toJson(contrat);
        pw.write(stringContract);
        pw.flush();
        pw.close();
    }

}
