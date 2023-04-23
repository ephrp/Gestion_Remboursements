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
 *Cette classe permet de creer un objet reclamation avec les attributs client, mois, contrat et remboursements
 */

import java.util.ArrayList;

public class Remboursements {
    String dossier ;
    String mois ;
    ArrayList<DonneesTabReclamations> remboursements ;

    Monnaie total;

    public Remboursements(String dossier, String mois, ArrayList<DonneesTabReclamations> remboursements) {
        this.dossier = dossier;
        this.mois = mois;
        this.remboursements = remboursements;
        total = new Monnaie(0);

        for (DonneesTabReclamations remboursement: remboursements) {
            total = total.additionner(remboursement.montant);
        }
    }

    public OutputFormat toOutputFormat() {
        return new OutputFormat(dossier, mois, remboursements, total.toString());
    }

}
