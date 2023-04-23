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
 *Cette classe permet de gerer l'exception
 */


import java.io.FileWriter;
import java.io.IOException;


public class ExceptionDonnee extends Throwable {

    private final static String DOSSIER_INVALIDE = "{\n" + "\"message\": \"Le dossier est invalide\"\n" + "}\n";
    private final static String MOIS_INVALIDE = "{\n" + "\"message\": \"Mois invalide\"\n" + "}\n";
    private final static String SOIN_INVALIDE = "{\n" + "\"message\": \"Soin invalide\"\n" + "}\n";
    private final static String DATE_SOIN_INVALIDE = "{\n" + "\"message\": \"La date du soin est invalide\"\n" + "}\n";
    private final static String MONTANT_INVALIDE = "{\n" + "\"message\": \"Montant de la réclamation invalide\"\n" + "}\n";
    private final static String DATE_RECLAMATION_INVALIDE = "{\n" + "\"message\": \"La date du soin et celle de la reclamation ne correspondent pas\"\n" + "}\n";
    private final static String DOSSIER_MANQUANT = "{\n" + "\"message\": \"Le champ Dossier est manquant dans le fichier Json\"\n" + "}\n";
    private final static String MOIS_MANQUANT = "{\n" + "\"message\": \"Le champ Mois est manquant dans le fichier Json\"\n" + "}\n";
    private final static String RECLAMATION_MANQUANT = "{\n" + "\"message\": \"Le champ Reclamations est manquant dans le fichier Json\"\n" + "}\n";
    private final static String CHAMP_MONTANT = "{\n" + "\"message\": \"Le champ Montant du soin ";
    private final static String CHAMP_DATE = "{\n" + "\"message\": \"Le champ Date du soin ";
    private final static String EST_MANQUANT = " est manquant dans le fichier Json\"\n" + "}\n";
    private final static String CHAMP_SOIN = "{\n" + "\"message\": \"Le champ Soin dans la partie reclamation à la position " ;

    private static void ecrireErreurDansFichierSortie(String msgErr, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write(msgErr);
        f.flush();
        f.close();
    }

    public static Exception estInvalideDossier(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(DOSSIER_INVALIDE, fichierSortie);
        System.err.println(DOSSIER_INVALIDE);
        throw new IOException();
    }

    public static Exception estInvalideMois(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(MOIS_INVALIDE, fichierSortie);
        System.err.println(MOIS_INVALIDE);
        throw new IOException();
    }

    public static Exception estInvalideSoin(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(SOIN_INVALIDE, fichierSortie);
        System.err.println(SOIN_INVALIDE);
        throw new IOException();
    }

    public static Exception estInvalideDateSoin(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(DATE_SOIN_INVALIDE, fichierSortie);
        System.err.println(DATE_SOIN_INVALIDE);
        throw new IOException();
    }

    public static Exception estInvalideMontant(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(MONTANT_INVALIDE, fichierSortie);
        System.err.println(MONTANT_INVALIDE);
        throw new IOException();
    }

    public static Exception estInvalideDateReclamation(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(DATE_RECLAMATION_INVALIDE, fichierSortie);
        System.err.println(DATE_RECLAMATION_INVALIDE);
        throw new IOException();
    }

    public static Exception champDossierManquant(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(DOSSIER_MANQUANT, fichierSortie);
        System.err.println(DOSSIER_MANQUANT);
        throw new IOException();
    }

    public static Exception champMoisManquant(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(MOIS_MANQUANT, fichierSortie);
        System.err.println(MOIS_MANQUANT);
        throw new IOException();
    }

    public static Exception champReclamationsManquant(String fichierSortie) throws IOException {
        ecrireErreurDansFichierSortie(RECLAMATION_MANQUANT, fichierSortie);
        System.err.println(RECLAMATION_MANQUANT);
        throw new IOException();
    }

    private static void ecrireErreurAvecSoinDansFichierSortie(String msgErr, int soin, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write(msgErr + soin + EST_MANQUANT);
        f.flush();
        f.close();
    }
    public static Exception champMontantManquant(int soin, String fichierSortie) throws IOException {
       ecrireErreurAvecSoinDansFichierSortie(CHAMP_MONTANT, soin, fichierSortie);
        System.err.println(CHAMP_MONTANT + soin + EST_MANQUANT);
        throw new IOException();
    }

    public static Exception champDateManquant(int soin, String fichierSortie) throws IOException {
        ecrireErreurAvecSoinDansFichierSortie(CHAMP_DATE, soin, fichierSortie);
        System.err.println(CHAMP_DATE + soin + EST_MANQUANT);
        throw new IOException();
    }

    public static Exception champSoinManquant(int index, String fichierSortie) throws IOException {
        ecrireErreurAvecSoinDansFichierSortie(CHAMP_SOIN, index, fichierSortie);
        System.err.println(CHAMP_SOIN + index + EST_MANQUANT);
        throw new IOException();
    }

    public static Exception champSupplementaire(String cleSupplementaire, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Erreur, le champ [" + cleSupplementaire+ "] est un champ supplémentaire non autorisé\"\n" + "}\n");
        f.flush();
        f.close();
        System.err.println("Le champ [" + cleSupplementaire+ "] est un champ supplémentaire non autorisé");
        throw new IOException();
    }

    public static Exception champSupplementaire(String cleSupplementaire, int soin, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Erreur, le champ [" + cleSupplementaire+ "] est un champ supplémentaire pour le soin " + soin +  " et n'est pas autorisé\"\n" + "}\n");
        f.flush();
        f.close();
        System.err.println("Le champ [" + cleSupplementaire+ "] est un champ supplémentaire pour le soin " + soin +  " et n'est pas autorisé");
        throw new IOException();
    }

}
