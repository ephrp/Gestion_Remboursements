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
 *Cette classe cree l'objet qui contient toutes les reclamations
 */

import org.json.JSONObject;
import java.util.ArrayList;
public class CreationObjetReclamations {

    /**
     * Cette methode permet d'initialiser les attributs de l'objet DonneesTabReclamations avec les valeurs du fichier d'entree qui ont ete validees.
     * @return l'objet DonneesTabReclamations avec ses attributs initialisés
     */
    public static DonneesTabReclamations initialiserObjetDonneesTabReclamations(JSONObject reclamation, String fichierSortie) throws Exception {
        int soin = 0;
        String date = "";
        Monnaie montant = null;
        if (ValidationDonnee.validerSoin(RecuperationDonnee.soin(reclamation), fichierSortie)) soin = RecuperationDonnee.soin(reclamation);
        if (ValidationDonnee.validerDateSoin(RecuperationDonnee.date(reclamation),fichierSortie)) date = RecuperationDonnee.date(reclamation);
        if (ValidationDonnee.validerMontant(RecuperationDonnee.montant(reclamation),fichierSortie)) montant = new Monnaie (RecuperationDonnee.montant(reclamation));
        return new DonneesTabReclamations(soin, date, montant);
    }

    /**
     * Cette methode permet d'ajouter à une liste reclamation tous les objets contenus dans le tableau reclamation du fichier d'entree.
     * @return la liste reclamations
     */
    public static ArrayList<DonneesTabReclamations> reclamations(String dateContrat, ArrayList<String> fichiers) throws Exception {
        ArrayList<DonneesTabReclamations> reclamations = new ArrayList<>();
        for (Object reclamation: RecuperationDonnee.reclamations(fichiers)) {
            DonneesTabReclamations InstanceDeReclamation =  initialiserObjetDonneesTabReclamations((JSONObject) reclamation, fichiers.get(1));
            if (!InstanceDeReclamation.date.startsWith(dateContrat)) {
                Statistiques.mettreAjourReclamationInvalide(Statistiques.fichierStatistiques);
                throw ExceptionDonnee.estInvalideDateReclamation(fichiers.get(1));
            }
            reclamations.add(InstanceDeReclamation);
        }
        Statistiques.mettreAjourReclamationValide(Statistiques.fichierStatistiques);
        RecuperationDonnee.mettreAjourTypeSoin(RecuperationDonnee.reclamations(fichiers));
        return reclamations;
    }

    /**
     * Cette methode permet d'initialiser les attributs de l'objet de type Reclamations avec les donnees du fichier d'entree qui ont ete valides.
     * @return l'objet de type reclamations contenant l'id du client, le contrat, le mois et le tableau des reclamations.
     */
    public static Reclamations initialiserObjetReclamations(ArrayList<String>fichier) throws Exception{
        String dossier = "";
        String mois = "";
        if (ValidationDonnee.validerClient(RecuperationDonnee.client(fichier), fichier.get(1)) && ValidationDonnee.validerContrat(RecuperationDonnee.contrat(fichier),fichier.get(1)))
            dossier = RecuperationDonnee.contrat(fichier) + RecuperationDonnee.client(fichier);
        if (ValidationDonnee.validerMois(RecuperationDonnee.mois(fichier),fichier.get(1))) mois = RecuperationDonnee.mois(fichier);
        return new Reclamations(dossier, mois, reclamations(mois,fichier));
    }

    public static void creerFichierRemboursement(String arg1,String arg2, String arg3) throws Exception {
        ArrayList<String> fichiers = new ArrayList<>();
        fichiers.add(arg1);
        fichiers.add(arg2);
        fichiers.add(arg3);
        Reclamations contrat = CreationObjetReclamations.initialiserObjetReclamations(fichiers);
        contrat.creerRemboursements();
        contrat.ecrireContratRemboursement(fichiers.get(1));
    }

}
