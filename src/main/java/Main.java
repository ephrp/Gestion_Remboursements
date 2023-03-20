import java.util.ArrayList;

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
    public static void main(String[] args) throws Exception{
        if (args.length != 3 || !(args[0].endsWith(".json") && args[1].endsWith(".json") && args[2].endsWith(".json"))) throw ExceptionFichier.messageErreur(LectureFichierJson.MSG_ARG_INVALIDE);
        String fichierEntree = args[0];
        String fichierSortie = args[1];
        String fichierDuSchema = args[2];
        ArrayList<String>fichiers = new ArrayList<>();
        fichiers.add( fichierEntree);
        fichiers.add( fichierSortie);
        fichiers.add(fichierDuSchema);
       Reclamations contrat = CreationObjetReclamations.initialiserObjetReclamations(fichiers);
       contrat.creerRemboursements();
       contrat.ecrireContratRemboursement(fichiers.get(1));
    }
}