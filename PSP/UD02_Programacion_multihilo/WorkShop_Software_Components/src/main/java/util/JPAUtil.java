package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    // "tienda" es el nombre de la persistence-unit de persistence.xml
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("tienda");

    public static EntityManager em() {
        return emf.createEntityManager();
    }

    public static void close() {
        emf.close();
    }
}
