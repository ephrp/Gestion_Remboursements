import org.junit.jupiter.api.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ValidationDonneeTest{

    private static final String FICHIER_SORTIE = "src/test/resources/sortieTest.json";
    private static String FICHIER_STATS_TEST_JSON = "src/test/resources/statsTest.json";

    @BeforeEach
    void init(){
        Statistiques.fichierStatistiques = FICHIER_STATS_TEST_JSON;
    }
    @Test
    @DisplayName("Test avec un chiffre valide ")
    void testEstUnChiffreValide() {
        assertTrue(ValidationDonnee.estUnChiffre('9'));
    }

    @Test
    @DisplayName("Test avec un chiffre invalide ")
    void testEstUnChiffreInvalide() {
        assertFalse(ValidationDonnee.estUnChiffre('a'));
        assertFalse(ValidationDonnee.estUnChiffre('.'));
    }

    @Test
    @DisplayName("Test avec un nombre de caracteres corrects ")
    void testNbreCharClientCorrect() {
        assertTrue(ValidationDonnee.nbreCharClient("012345"));
    }

    @Test
    @DisplayName("Test avec un nombre de caracteres incorrects ")
    void testNbreCharClientIncorrect() {
        assertFalse(ValidationDonnee.nbreCharClient("01234"));
        assertFalse(ValidationDonnee.nbreCharClient("0123456"));
    }

    @Test
    @DisplayName("Test avec les caracteres qui sont uniquement des chiffres")
    void testValiderCharClientCorrect() {
        assertTrue(ValidationDonnee.validerCharClient("0123454"));
    }

    @Test
    @DisplayName("Test avec les caracteres qui ne sont pas uniquement des chiffres")
    void testValiderCharClientIncorrect() {
        assertFalse(ValidationDonnee.validerCharClient("aa123456"));
        assertFalse(ValidationDonnee.validerCharClient("01@45"));
    }

    @Test
    @DisplayName("Test avec client valide")
    void testValiderClientvalide() throws Exception {
        assertTrue(ValidationDonnee.validerClient("123456", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec client invalide")
    void testValiderClientInvalide() {
        assertThrows(IOException.class, () -> ValidationDonnee.validerClient("12345aa", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec contrat valide")
    void validerContratValide() throws Exception {
        assertTrue(ValidationDonnee.validerContrat('A', FICHIER_SORTIE));
        assertTrue(ValidationDonnee.validerContrat('E', FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec contrat invalide")
    void validerContratInvalide() {
        assertThrows(IOException.class, () ->ValidationDonnee.validerContrat('M', FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec mois valide")
    void validerMoisValide() throws Exception {
        assertTrue(ValidationDonnee.validerMois("2023-01", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec mois invalide")
    void validerMoisInvalide() {
        assertThrows(IOException.class, () ->ValidationDonnee.validerMois("2023-13", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec soin valide")
    void validerSoinValide() throws Exception {
        assertTrue(ValidationDonnee.validerSoin(0, FICHIER_SORTIE));
        assertTrue(ValidationDonnee.validerSoin(100, FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec soin invalide")
    void validerSoinInvalide() {
        assertThrows(IOException.class, () ->ValidationDonnee.validerSoin(900, FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec la date du soin  valide ")
    void validerDateSoinValide() throws Exception {
        assertTrue(ValidationDonnee.validerDateSoin("2022-01-01", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec la date du soin invalide")
    void validerDateSoinInvalide() {
        assertThrows(IOException.class, () ->ValidationDonnee.validerDateSoin("2022-13-29", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec montant dont les caracteres sont valides")
    void validerCharMontantValide() {
        assertTrue(ValidationDonnee.validerCharMontant("1,234566.23"));
    }

    @Test
    @DisplayName("Test avec montant dont les caracteres ne sont pas valides")
    void validerCharMontantInvalide() {
        assertFalse(ValidationDonnee.validerCharMontant("1@234566.23"));
        assertFalse(ValidationDonnee.validerCharMontant("E1234566.23"));
    }

    @Test
    @DisplayName("Test avec montant valide")
    void validerMontantValide() throws Exception {
        assertTrue(ValidationDonnee.validerMontant("123,45$", FICHIER_SORTIE));
    }

    @Test
    @DisplayName("Test avec montant invalide")
    void validerMontantInvalide() {
        assertThrows(IOException.class, () ->ValidationDonnee.validerMontant("123,45", FICHIER_SORTIE));
        assertThrows(IOException.class, () ->ValidationDonnee.validerMontant("123,45a", FICHIER_SORTIE));
    }
}