import org.everit.json.schema.ValidationException;
import org.json.JSONObject;
import org.json.JSONTokener;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationFichierEntreeTest {

    private static JSONObject ObjetFichierEntreeValide;

    private static JSONObject objetSchema;
    private static String fichierEntree = "fichierEntree.json";
    private static String fichierAbsent = "Absent.json";
    private static String fichierSortie = "fichierSortie.json";

    private static String fichierEntreeInvalide = "fichierInvalide.json";
    private static String  fichierSchema = "schema.json";
    private static String fichierReclamationManquante = "fichierReclamationManquant.json";
    private static String fichierDossierManquant = "fichierDossierManquant.json";
    private static String fichierMoisManquant = "fichierMoisManquant.json";
    private static String fichierMontantManquant = "fichierMoisManquant.json";
    private static String fichierDateManquant = "fichierDateManquant.json";
    private static String fichierSoinManquant = "fichierSoinManquant.json";
    private static String fichierChampSuplementaireReclamation = "fichierChampSuplementaireReclamation.json";

    @BeforeEach
    void init() {
        try {

            ObjetFichierEntreeValide = new JSONObject(new JSONTokener(new FileInputStream(fichierEntree)));
            objetSchema = new JSONObject(new JSONTokener(new FileInputStream(fichierSchema)));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testChargerFichierComparaisonValide() throws Exception {
        assertEquals(objetSchema.toString(),ValidationFichierEntree.chargerFichierComparaison(fichierSchema).toString());
    }

    @Test
    public void testChargerFichierComparaisonInvalide(){
        assertThrows(FileNotFoundException.class,()-> ValidationFichierEntree.chargerFichierComparaison(fichierAbsent));
    }

    @Test
    @DisplayName("Test la validation d'un fichier JSON valide")
    void testLireJson() throws Exception {
        assertEquals(ObjetFichierEntreeValide.toString(), ValidationFichierEntree.lireJson(fichierEntree, fichierSchema, fichierSortie).toString());
    }

    @Test
    @DisplayName("Test la validation d'un fichier JSON avec un champ supplementaire")
    void testLireJsonInvalide() {
        assertThrows(ValidationException.class,()-> ValidationFichierEntree.lireJson(fichierEntreeInvalide, fichierSchema, fichierSortie));

    }

    //To do
    @Test
    @DisplayName("Teste la gestion des erreurs pour un dossier manquant")
    public void testGererErreurChampDossierManquant() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierDossierManquant, fichierSchema, fichierSortie));
    }

    //To do
    @Test
    @DisplayName("Teste la gestion des erreurs pour un mois manquant")
    public void testGererErreurChampMoisManquant() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierMoisManquant, fichierSchema, fichierSortie));
    }


    @Test
    @DisplayName("Teste la gestion des erreurs pour une réclamation manquante")
    public void testGererErreurChampReclamationsManquant() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierReclamationManquante, fichierSchema, fichierSortie));
    }

    @Test
    @DisplayName("Teste la gestion des erreurs pour un montant manquant")
    public void testGererErreurChampMontantManquant() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierMontantManquant, fichierSchema, fichierSortie));
    }

    @Test
    @DisplayName("Teste la gestion des erreurs pour une date manquante")
    public void testGererErreurChampDateManquant() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierDateManquant, fichierSchema, fichierSortie));
    }

    @Test
    @DisplayName("Teste la gestion des erreurs pour un soin manquant")
    public void testGererErreurChampSoinManquant() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierSoinManquant, fichierSchema, fichierSortie));
    }

    @Test
    @DisplayName("Teste la gestion des erreurs pour une clé supplémentaire de l'objet Reclamation")
    public void testGererErreurChampSupplementaireReclamation() {
        assertThrows(ExceptionDonnee.class,()-> ValidationFichierEntree.lireJson(fichierChampSuplementaireReclamation, fichierSchema, fichierSortie));
    }
 }