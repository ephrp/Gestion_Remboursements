import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ValidationDonneeTest{

    private static String  fichierSortie = "fichierSortie.json";

    @Test
    void estUnChiffre() {
        assertTrue(ValidationDonnee.estUnChiffre('9'));
        assertFalse(ValidationDonnee.estUnChiffre('a'));
        assertFalse(ValidationDonnee.estUnChiffre('.'));
    }

    @Test
    void nbreCharClient() {
        assertTrue(ValidationDonnee.nbreCharClient("012345"));
        assertFalse(ValidationDonnee.nbreCharClient("01234"));
        assertFalse(ValidationDonnee.nbreCharClient("0123456"));
    }

    @Test
    void validerCharClient() {
        assertTrue(ValidationDonnee.validerCharClient("0123454"));
        assertFalse(ValidationDonnee.validerCharClient("aa123456"));
        assertFalse(ValidationDonnee.validerCharClient("01@45"));
    }

    @Test
    void validerClientvalide() throws Exception {
        assertTrue(ValidationDonnee.validerClient("123456",fichierSortie));
    }

    @Test
    void validerClientInvalide() throws Exception {
        assertThrows(ExceptionDonnee.class, () -> ValidationDonnee.validerClient("12345aa",fichierSortie));
    }


    @Test
    void validerContratValide() throws Exception {
        assertTrue(ValidationDonnee.validerContrat('A',fichierSortie));
        assertTrue(ValidationDonnee.validerContrat('E',fichierSortie));
    }

    @Test
    void validerContratInvalide() throws Exception {
        assertThrows(ExceptionDonnee.class, () ->ValidationDonnee.validerContrat('M',fichierSortie));
    }

    @Test
    void validerMoisValide() throws Exception {
        assertTrue(ValidationDonnee.validerMois("2023-01",fichierSortie));
    }

    @Test
    void validerMoisInvalide() throws Exception {
        assertThrows(ExceptionDonnee.class, () ->ValidationDonnee.validerMois("2023-13",fichierSortie));
    }

    @Test
    void validerSoinValide() throws Exception {
        assertTrue(ValidationDonnee.validerSoin(0, fichierSortie));
        assertTrue(ValidationDonnee.validerSoin(100, fichierSortie));
    }

    @Test
    void validerSoinInvalide() throws Exception {
        assertThrows(ExceptionDonnee.class, () ->ValidationDonnee.validerSoin(900, fichierSortie));
    }

    @Test
    void validerDateSoinValide() throws Exception {
        assertTrue(ValidationDonnee.validerDateSoin("2022-01-01", fichierSortie));
    }

    @Test
    void validerDateSoinInvalide() throws Exception {
        assertThrows(ExceptionDonnee.class, () ->ValidationDonnee.validerDateSoin("2022-13-29", fichierSortie));
    }

    @Test
    void validerCharMontantValide() {
        assertTrue(ValidationDonnee.validerCharMontant("1,234566.23"));
        assertFalse(ValidationDonnee.validerCharMontant("1@234566.23"));
        assertFalse(ValidationDonnee.validerCharMontant("E1234566.23"));
    }


    @Test
    void validerMontantValide() throws Exception {
        assertTrue(ValidationDonnee.validerMontant("123,45$", fichierSortie));
    }

    @Test
    void validerMontantInvalide() throws Exception {
        assertThrows(ExceptionDonnee.class, () ->ValidationDonnee.validerMontant("123,45", fichierSortie));
        assertThrows(ExceptionDonnee.class, () ->ValidationDonnee.validerMontant("123,45a", fichierSortie));
    }
}