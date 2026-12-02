package app;

import java.util.logging.Level;
import java.util.logging.Logger;

import controllers.AppController;
import util.JPAUtil;

public class Principal {
    // Hibernate escribe en consola mucha información al arrancar (mensajes INFO y WARN).
    // Solo queremos ver sus errores graves. El Logger se guarda en un campo porque,
    // si no, Java podría liberarlo y se perdería el nivel que le ponemos.
    private static final Logger LOG_HIBERNATE = Logger.getLogger("org.hibernate");

    public static void main(String[] args) {
        LOG_HIBERNATE.setLevel(Level.SEVERE);

        try {
            new AppController().run();
        } catch (IllegalStateException e) {
            System.out.println("Entrada cerrada. Saliendo.");
        } finally {
            // Cerramos la conexión con la base de datos al salir
            JPAUtil.close();
        }
    }
}
