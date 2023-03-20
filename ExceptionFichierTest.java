import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionFichierTest {

        @Test
        public void testMessageErreurValide() {
            Exception exception = ExceptionFichier.messageErreur("Erreur de fichier");
            assertNotNull(exception);
            assertEquals("Erreur de fichier", exception.getMessage());
        }

        @Test
        public void testMessageErreurInvalide() {
            assertThrows(IllegalArgumentException.class, () -> {
                ExceptionFichier.messageErreur(null);
            });
        }

        @Test
        public void testGestionExceptions() {
            assertThrows(Exception.class, () -> {
                ExceptionFichier.messageErreur("Erreur de fichier");
            });
        }
}
