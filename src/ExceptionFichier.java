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
 * Cette classe permet de gerer les exceptions
 */
public class ExceptionFichier {
    public static Exception messageErreur(String message) {
        System.out.println(message);
        System.exit(-1);

        return null;
    }
}
