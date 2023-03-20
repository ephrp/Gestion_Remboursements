import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class RecuperationDonneeTest {

    private static JSONObject resultat;
    private static String fichierEntree = "fichierEntree.json";
    private static String fichierSortie = "fichierSortie.json";
    private static String fichierSchema = "schema.json";
    private  JSONArray reclamations;
    private ArrayList<String>fichiers = new ArrayList<>();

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
        dossier = null;
        client = null;
        contrat = ' ';
        mois = null;
        reclamation = null;
        date = null;
        soin = 0;

    }
    @Test
    void reclamationsTest() throws Exception {

        assertEquals(RecuperationDonnee.reclamations(fichiers).toString(), reclamations.toString());

    }

    @Test
    void dossierTest() throws Exception {
        assertNotNull(dossier);
        assertTrue(dossier.length() > 0);
        assertEquals(RecuperationDonnee.dossier(fichiers), dossier);
    }

    @Test
    void clientTest() throws Exception {
        assertNotNull(client);
        assertTrue(client.length() > 0);
        assertEquals(RecuperationDonnee.client(fichiers), client);
    }

    @Test
    void contratTest() throws Exception {
        assertEquals(RecuperationDonnee.contrat(fichiers), contrat);
    }

    @Test
    void moisTest() throws Exception {
        assertNotNull(mois);
        assertTrue(mois.length() > 0);
        assertEquals(RecuperationDonnee.mois(fichiers), mois);
    }

    @Test
    void soinTest() {
        soin = RecuperationDonnee.soin(reclamation);
        assertEquals(RecuperationDonnee.soin(reclamation), soin);
    }

    @Test
    void dateTest() {
        assertNotNull(date);
        assertTrue(date.length() > 0);
        assertEquals(RecuperationDonnee.date(reclamation), date);
    }

}