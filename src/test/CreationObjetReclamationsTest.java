import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CreationObjetReclamationsTest {

    private static JSONObject resultat;
    private static String fichierEntree = "fichierEntree.json";
    private static String fichierSortie = "fichierSortie.json";
    private static String fichierSchema = "schema.json";
    private  JSONArray reclamations;
    private ArrayList<String>fichiers = new ArrayList<>();
    private static String  fichierEntreeInvalide = "reclamationInvalide.json";
    private String dossier;
    private String client;
    private char contrat;
    private  String mois;
    private JSONObject reclamation;
    private  String date;
    private int soin;


    @BeforeEach
    void init() {
        try {
            fichiers.add(fichierEntree);
            fichiers.add(fichierSortie);
            fichiers.add(fichierSchema);
            resultat = new JSONObject(new JSONTokener(new FileInputStream(fichierEntree)));
            reclamations = resultat.getJSONArray("reclamations");
            dossier = (String) resultat.get("dossier");
            client = dossier.substring(1);
            contrat = dossier.charAt(0);
            mois = (String) resultat.get("mois");
            reclamation = reclamations.getJSONObject(0);
            date = (String) reclamation.get("date");
            soin = (int) reclamation.get("soin");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @AfterEach
    void tearDown() {
        reclamations = null;
    }


    @Test
    public void testInitialiserObjetDonneesTabReclamationsValide() throws Exception {
        DonneesTabReclamations donneesTabReclamations = CreationObjetReclamations.initialiserObjetDonneesTabReclamations(reclamation,fichierSortie);
        assertEquals(reclamation.get("soin"), donneesTabReclamations.soin);
        assertEquals(reclamation.get("date").toString(), donneesTabReclamations.date);
        assertEquals(new Monnaie((String) reclamation.get("montant")).toString(), donneesTabReclamations.montant.toString());
    }


    @Test
    public void testReclamationsValide() throws Exception {
        ArrayList<DonneesTabReclamations> reclamations = CreationObjetReclamations.reclamations(date,fichiers);
        assertEquals(2, reclamations.size());
        assertEquals(soin, reclamations.get(0).soin);
        assertEquals(date, reclamations.get(0).date);
        assertEquals(new Monnaie((String) reclamation.get("montant")).toString(), reclamations.get(0).montant.toString());
    }


    @Test
    public void testReclamationsInvalide() {
        assertThrows(ExceptionDonnee.class,()-> {
            CreationObjetReclamations.reclamations("2023-01", fichiers);
        });
    }

    @Test
    public void testInitialiserObjetReclamations() throws Exception {
        Reclamations reclamationsObj = CreationObjetReclamations.initialiserObjetReclamations(fichiers);
        assertEquals(dossier, reclamationsObj.dossier);
        assertEquals(mois, reclamationsObj.mois);
    }
}