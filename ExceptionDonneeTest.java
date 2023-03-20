import org.junit.jupiter.api.Test;

import java.io.File;


import static org.junit.jupiter.api.Assertions.*;

class ExceptionDonneeTest {

    @Test
    void estInvalideDossier() {
        assertThrows(Exception.class, () -> {
            ExceptionDonnee.estInvalideDossier(ValidationDonnee.fichierSortie);
            File file = new File(ValidationDonnee.fichierSortie);
            assertTrue(file.exists());
            assertTrue(file.isFile());
            file.delete();
        });
    }
}