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
 *Cette classe permet de creer l'objet qui va contenir les donnees du tableau remboursement
 */
public class DonneesTabReclamations {
    int soin;
    String date;
    String montant;

    public DonneesTabReclamations(int soin, String date, double montant) {
        this.soin = soin;
        this.date = date;
        this.montant = String.format("%.2f", montant) + "$";
    }
}
