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
    String client ;
    String mois ;
    String contrat;
    ArrayList<DonneesTabReclamations> remboursements ;

    public Remboursements(String client, String contract, String mois, ArrayList<DonneesTabReclamations> remboursements) {
        this.client = client;
        this.mois = mois;
        this.contrat = contract;
        this.remboursements = remboursements;
    }

}
