import java.util.ArrayList;

/**
 * Cette classe permet de maintenir le format souhaiter au fichier de sortie.
 *  Les classes Remboursements et DonneesTabReclamations ont pour attribut le type Monnaie, ce qui nous empeche de directement ecrire ses attributs dans le fichier de sortie.
 *  Les classes OutputFormat et OutputData reglent ce probleme en utilisant let type String pour les attributs total et montant.
 */

public class OutputFormat {
    String dossier ;
    String mois ;
    ArrayList<OutputData> remboursements ;
    String total;

    public OutputFormat(String dossier, String mois, ArrayList<DonneesTabReclamations> remboursements, String total) {
        this.dossier = dossier;
        this.mois = mois;
        this.total = total;
        this.remboursements = new ArrayList<>();
        for (DonneesTabReclamations remboursement: remboursements) {
            this.remboursements.add(new OutputData(remboursement.soin, remboursement.date, remboursement.montant.toString()));
        }
    }
    private static class OutputData {
        int soin;
        String date;
        String montant;

        public OutputData(int soin, String date, String montant) {
            this.soin = soin;
            this.date = date;
            this.montant = montant;
        }
    }

}
