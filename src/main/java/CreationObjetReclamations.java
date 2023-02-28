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
    public static DonneesTabReclamations initialiserObjetDonneesTabReclamations(JSONObject reclamation) throws Exception {
        int soin = 0;
        String date = "";
        double montant = 0;
        if (ValidationDonnee.validerSoin(RecuperationDonnee.soin(reclamation))) soin = RecuperationDonnee.soin(reclamation);
        if (ValidationDonnee.validerDateSoin(RecuperationDonnee.date(reclamation))) date = RecuperationDonnee.date(reclamation);
        if (ValidationDonnee.validerMontant(RecuperationDonnee.montant(reclamation))) montant = Double.parseDouble(RecuperationDonnee.montant(reclamation).replace("$", ""));
        return new DonneesTabReclamations(soin, date, montant);
    }

    /**
     * Cette methode permet d'ajouter à une liste reclamation tous les objets contenus dans le tableau reclamation du fichier d'entree.
     * @return la liste reclamations
     */
    public static ArrayList<DonneesTabReclamations> reclamations(String dateContrat) throws Exception {
        ArrayList<DonneesTabReclamations> reclamations = new ArrayList<DonneesTabReclamations>();
        for (Object reclamation: RecuperationDonnee.reclamations()) {
            DonneesTabReclamations InstanceDeReclamation =  initialiserObjetDonneesTabReclamations((JSONObject) reclamation);
            if (!InstanceDeReclamation.date.startsWith(dateContrat)) {
                throw ExceptionDonnee.donneesInvalides();
            }
            reclamations.add(InstanceDeReclamation);
        }
        return reclamations;
    }

    /**
     * Cette methode permet d'initialiser les attributs de l'objet de type Reclamations avec les donnees du fichier d'entree qui ont ete valides.
     * @return l'objet de type reclamations contenant l'id du client, le contrat, le mois et le tableau des reclamations.
     */
    public static Reclamations initialiserObjetReclamations() throws Exception{
        String client = "";
        String mois = "";
        String contrat = "";
        if (ValidationDonnee.validerClient(RecuperationDonnee.client())) client = RecuperationDonnee.client();
        if (ValidationDonnee.validerMois(RecuperationDonnee.mois())) mois = RecuperationDonnee.mois();
        if (ValidationDonnee.validerContrat(RecuperationDonnee.contrat())) contrat = RecuperationDonnee.contrat();
        return new Reclamations(client, contrat, mois, reclamations(mois));
    }

}
