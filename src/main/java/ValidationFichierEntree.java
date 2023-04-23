/**
 *Cette classe permet de valider le fichier d'entree
 */
import org.everit.json.schema.Schema;
import org.everit.json.schema.ValidationException;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class ValidationFichierEntree {

    public final static String MSG_ERR_FIC_COMP_JSON = "Le fichier json de comparaison est manquant";
    public final static String FIC_COMP_JSON_INVALIDE = "Le fichier json de comparaison est invalide";

    /**
     * Cette methode permet de charger le fichier schema.json qui servira de comparaison avec le fichier d'entree
     *
     * @return le fichier de comparaison en objet json
     * @throws FileNotFoundException
     */
    public static JSONObject chargerFichierComparaison(String fichierDuSchema) throws Exception {
        try {
            JSONTokener fichierSchema = new JSONTokener(new FileInputStream(fichierDuSchema));
            return new JSONObject(fichierSchema);
        } catch (FileNotFoundException e) {
            System.err.println(MSG_ERR_FIC_COMP_JSON);
            throw new FileNotFoundException();
        }catch (JSONException ex){
            System.err.println(FIC_COMP_JSON_INVALIDE);
            throw new JSONException(ex);
        }
    }

    /**
     * Cette methode permet de valider le fichier d'entree
     *
     * @return le fichier d'entree valide
     * @throws Exception
     */
    public static JSONObject lireJson(String fichierEntree, String fichierDuSchema, String fichierSortie ) throws Exception {
        try {
            Schema Valideur = SchemaLoader.load(chargerFichierComparaison(fichierDuSchema));
            Valideur.validate(LectureFichierJson.lireFichierD_Entree(fichierEntree));
        } catch (ValidationException e) {
            Statistiques.mettreAjourReclamationInvalide(Statistiques.fichierStatistiques);
            ArrayList<String> tmp = new ArrayList<>();
            tmp.add(fichierEntree);
            tmp.add(fichierSortie);
            gererCatch(e, tmp);
        }
        return LectureFichierJson.lireFichierD_Entree(fichierEntree);
    }

    public static void gererCatch (ValidationException cause,  ArrayList<String> fichiers) throws Exception {
        ValidationException exception = cause.getCausingExceptions().size() == 0 ? cause : cause.getCausingExceptions().get(0);
        gererErreur(obtenirMessageErreur((String.valueOf(exception))), fichiers);
        System.exit(10);
    }

    public static String obtenirMessageErreur(String erreur) {
        ArrayList<String> ListeErreur = new ArrayList<>(Collections.singleton(erreur));
        System.out.println(ListeErreur.get(0));
        return ListeErreur.get(0);
    }

    public static void gererErreur(String msgErreur, ArrayList<String> fichiers) throws Exception {

        gererDossierManquant(msgErreur, fichiers.get(1));
        gererMoisManquant(msgErreur, fichiers.get(1));
        gererReclamations(msgErreur, fichiers);
        gererCleSupplementaire(msgErreur, fichiers);
    }

    public static void gererDossierManquant (String msgErreur, String fichierSortie) throws Exception {
        if (msgErreur.contains("dossier") && !msgErreur.contains("extraneous key")) throw ExceptionDonnee.champDossierManquant(fichierSortie);
    }

    public static void gererMoisManquant (String msgErreur, String fichierSortie) throws Exception {
        if (msgErreur.contains("mois") &&
                !msgErreur.contains("extraneous key")) throw ExceptionDonnee.champMoisManquant(fichierSortie);
    }

    public static void gererReclamations (String msgErreur, ArrayList<String> fichiers) throws Exception {
        if (msgErreur.contains("reclamations") && !msgErreur.contains("extraneous key")) {
            gererSoinManquant(msgErreur, fichiers.get(1));
            gererMontantManquant(msgErreur, fichiers);
            gererDateManquant(msgErreur, fichiers);
            throw ExceptionDonnee.champReclamationsManquant(fichiers.get(1));
        }
    }

    public static void gererMontantManquant (String msgErreur, ArrayList<String> fichiers) throws Exception {
        if (msgErreur.contains("montant")) {
            int index = Integer.parseInt(msgErreur.replaceAll("\\D+", ""));
            int soin = (int) LectureFichierJson.lireFichierD_Entree(fichiers.get(0)).getJSONArray("reclamations").getJSONObject(index).get("soin");
            throw ExceptionDonnee.champMontantManquant(soin, fichiers.get(1));
        }
    }
    public static void gererDateManquant (String msgErreur, ArrayList<String> fichiers) throws Exception {
        if (msgErreur.contains("date")) {
            int index = Integer.parseInt(msgErreur.replaceAll("\\D+", ""));
            int soin = (int) LectureFichierJson.lireFichierD_Entree(fichiers.get(0)).getJSONArray("reclamations").getJSONObject(index).get("soin");
            throw ExceptionDonnee.champDateManquant(soin,fichiers.get(1));
        }
    }
    public static void gererSoinManquant (String msgErreur, String fichierSortie) throws Exception {
        if (msgErreur.contains("soin")) {
            int index = Integer.parseInt(msgErreur.replaceAll("\\D+", ""));
            throw ExceptionDonnee.champSoinManquant(index,fichierSortie);
        }
    }

    public static void gererCleSupplementaire(String msgErreur,ArrayList<String> fichiers) throws Exception {
            int debutIndex = msgErreur.indexOf("[") + 1;
            int finIndex = msgErreur.indexOf("]", debutIndex);
            String cleSuppelementaire = msgErreur.substring(debutIndex, finIndex);
            gererCleSupplementaireReclamation(msgErreur,cleSuppelementaire,fichiers);
            throw ExceptionDonnee.champSupplementaire(cleSuppelementaire,fichiers.get(1));
    }
    public static void gererCleSupplementaireReclamation (String msgErreur, String cleSuppelementaire, ArrayList<String> fichiers) throws Exception {
        if (msgErreur.contains("reclamations") && msgErreur.contains("extraneous key")) {
            int index = Integer.parseInt(msgErreur.replaceAll("\\D+", ""));
            int soin = (int) LectureFichierJson.lireFichierD_Entree(fichiers.get(0)).getJSONArray("reclamations").getJSONObject(index).get("soin");
            throw ExceptionDonnee.champSupplementaire(cleSuppelementaire, soin,fichiers.get(1));
        }
    }
}


