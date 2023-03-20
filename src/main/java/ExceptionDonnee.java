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
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class ExceptionDonnee extends Throwable {
    public static Exception estInvalideDossier(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Dossier est invalide\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception estInvalideMois(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Mois invalide\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception estInvalideSoin(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Soin invalide\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception estInvalideDateSoin(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"La date du soin est invalide\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception estInvalideMontant(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Montant de la réclamation invalide\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception estInvalideDateReclamation(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"La date du soin et celle de la reclamation ne correspondent pas\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }
    public static Exception champDossierManquant(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Le champ Dossier est manquant dans le fichier Json\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }
    public static Exception champMoisManquant(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Le champ Mois est manquant dans le fichier Json\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }
    public static Exception champReclamationsManquant(String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Le champ Reclamations est manquant dans le fichier Json\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception champMontantManquant(int soin, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Le champ Montant du soin " + soin + " est manquant dans le fichier Json\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }
    public static Exception champDateManquant(int soin, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Le champ Date du soin " + soin + " est manquant dans le fichier Json\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception champSoinManquant(int index, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Le champ Soin dans la partie reclamation à la position " + index + " est manquant dans le fichier Json\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }
    public static Exception champSupplementaire(String cleSupplementaire, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Erreur, le champ " + cleSupplementaire+ " est un champ supplémentaire non autorisé\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

    public static Exception champSupplementaire(String cleSupplementaire, int soin, String fichierSortie) throws IOException {
        FileWriter f = new FileWriter(fichierSortie);
        f.write("{\n" + "\"message\": \"Erreur, le champ " + cleSupplementaire+ " est un champ supplémentaire pour le soin " + soin +  " non autorisé\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }

}
