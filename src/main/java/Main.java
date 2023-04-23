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


public class Main {
   final static String MSG_ARG_INVALIDE = "Argument(s) recu(s) en parametre invalide(s)";

    public static void main(String[] args) {
        try {
            if (args.length == 4 && (args[0].endsWith(".json") && args[1].endsWith(".json") && args[2].endsWith(".json") && args[3].equals("-S"))) {
                Statistiques.afficherStatistiques(Statistiques.fichierStatistiques);
            } else if (args.length == 4 && (args[0].endsWith(".json") && args[1].endsWith(".json") && args[2].endsWith(".json") && args[3].equals("-SR"))) {
                Statistiques.reinitialiserStatistiques(Statistiques.fichierStatistiques);
            } else if (args.length == 3 && (args[0].endsWith(".json") && args[1].endsWith(".json") && args[2].endsWith(".json"))) {
                CreationObjetReclamations.creerFichierRemboursement(args[0], args[1], args[2]);
            } else {
                System.out.println(MSG_ARG_INVALIDE);
            }
        }catch (Exception e){
            System.exit(-1);
        }
    }
}