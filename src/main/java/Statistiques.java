import com.google.gson.*;
import java.io.*;
import java.util.LinkedHashMap;
import java.util.Map;
public class Statistiques {
    private static JsonObject stats;
    public static String fichierStatistiques = "stats.json";
    private static final String NB_RECLAMATIONS_VALIDES = "Nombre de reclamations valides";
    private static final String NB_RECLAMATIONS_INVALIDES = "Nombre de reclamations invalides";
    private static final String[] CLES_SOINS = {"Nombre de soin 0", "Nombre de soin 100", "Nombre de soin 150", "Nombre de soin 175","Nombre de soin 200",
            "Nombre de soin 300-399", "Nombre de soin 400", "Nombre de soin 500", "Nombre de soin 600", "Nombre de soin 700"};

    /**
     * Lit les statistiques à partir du fichier si elles existent
     * @return Un JsonObject contenant les statistiques lues ou null si le fichier n'existe pas
     */
    public static JsonObject lireFichierStatistiques(){
        File fichierStatistiques = new File(Statistiques.fichierStatistiques);
        JsonObject statistiques = null;
        if (fichierStatistiques.exists()){
            try {
                BufferedReader reader = new BufferedReader(new FileReader(Statistiques.fichierStatistiques));
                Gson gson = new Gson();
                statistiques = gson.fromJson(reader, JsonObject.class);
                reader.close();
            }catch (IOException e){
                System.err.println(e.getMessage());
                throw new RuntimeException();
            }
        }
        return statistiques;
    }

    /**
     * Initialise les statistiques par défaut en ajoutant les clés et les valeurs correspondantes dans un JsonObject
     * @param stats Un JsonObject
     */
    public static void creerStatistiquesParDefaut(JsonObject stats){
        Map<String, Integer> donneesStats = new LinkedHashMap<>();
        donneesStats.put(NB_RECLAMATIONS_VALIDES, 0);
        donneesStats.put(NB_RECLAMATIONS_INVALIDES, 0);
        for (String cle : CLES_SOINS) {
            stats.addProperty(cle, 0);
        }
        for (String key : donneesStats.keySet()) {
            stats.addProperty(key, donneesStats.get(key));
        }
    }

    /**
     * Écrit les statistiques passées en paramètre dans le fichier de statistiques
     * @param stats Un JsonObject contenant les statistiques.
     */
    public static void ecrireStats(JsonObject stats){
        try {
            ecrireDansLeFichierDeStatistiques(new File(fichierStatistiques), stats);
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture des statistiques dans le fichier");
            throw new RuntimeException();
        }
    }

    // Initialisation des statistiques
    static {
        JsonObject statsLues = lireFichierStatistiques();
        if (statsLues != null) {
            stats = statsLues;
        } else {
            stats = new JsonObject();
            creerStatistiquesParDefaut(stats);
            ecrireStats(stats);
        }
    }

    public static void setStats(JsonObject stats) {
        Statistiques.stats = stats;
    }

    public static JsonObject getStats() {
        return stats;
    }

    /**
     * Met à jour le nombre de reclamations invalides
     * @param statisticFile
     * @throws IOException
     */
    public static void mettreAjourReclamationInvalide(String statisticFile) throws IOException {
        incrementerCompteurPropriete(NB_RECLAMATIONS_INVALIDES);
        ecrireDansLeFichierDeStatistiques(new File(statisticFile), stats);
    }

    /**
     * Incrémente le compteur d'une propriété recue en paramètre
     * @param propriete
     */
    public static void incrementerCompteurPropriete(String propriete){
        stats.addProperty(propriete, stats.get(propriete).getAsInt() + 1);
    }

    /**
     * Met à jour le nombre de reclamations valides
     * @param statisticFile
     * @throws IOException
     */
    public static void mettreAjourReclamationValide(String statisticFile) throws IOException {
        incrementerCompteurPropriete(NB_RECLAMATIONS_VALIDES);
        ecrireDansLeFichierDeStatistiques(new File(statisticFile), stats);
    }

    /**
     * Réinitialise les statistiques
     * @param statisticFile
     */
    public static void reinitialiserStatistiques(String statisticFile){
        try {
            FileReader fichierAreinit = new FileReader(statisticFile);
            JsonElement jsonElement = JsonParser.parseReader(fichierAreinit);
            JsonObject stats = jsonElement.getAsJsonObject();
            for (String key : stats.keySet()) {
                stats.addProperty(key, 0);
            }
            ecrireDansLeFichierDeStatistiques(new File(statisticFile),stats);
            System.out.println("Les statistiques ont été remises a 0");
        } catch (IOException e) {
            System.err.println(e.getMessage());
            throw new RuntimeException();
        }
    }

    /**
     * Affiche les statistiques
     * @param statisticFile
     */
    public static void afficherStatistiques(String statisticFile){
        try {
            BufferedReader br = new BufferedReader(new FileReader(statisticFile));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            throw new RuntimeException();
        }
    }

    /**
     * Écrit dans le fichier des statistiques
     * @param cheminFic
     * @param fichierStat
     * @throws IOException
     */
    public static void ecrireDansLeFichierDeStatistiques(File cheminFic, JsonObject fichierStat) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter fileWriter = new FileWriter(cheminFic);
        gson.toJson(fichierStat, fileWriter);
        fileWriter.flush();
        fileWriter.close();
    }


}
