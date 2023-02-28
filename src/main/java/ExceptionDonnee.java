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


public class ExceptionDonnee {
    public static Exception donneesInvalides() throws IOException {
        FileWriter f = new FileWriter(LectureFichierJson.fichierSortie);
        f.write("{\n" + "\"message\": \"Données invalides\"\n" + "}\n");
        f.flush();
        f.close();
        System.exit(-1);
        return null;
    }
}
