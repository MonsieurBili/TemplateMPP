package util;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class HibernateUtils {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if ((sessionFactory == null) || (sessionFactory.isClosed())) {
            sessionFactory = createNewSessionFactory();
        }
        return sessionFactory;
    }

    private static SessionFactory createNewSessionFactory() {
        Properties properties = new Properties();
        try (InputStream input = HibernateUtils.class.getClassLoader()
                .getResourceAsStream("hibernate.properties")) {
            if (input == null) {
                throw new IllegalStateException("hibernate.properties not found on classpath");
            }
            properties.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to load hibernate.properties", exception);
        }

        sessionFactory = new Configuration()
                .addProperties(properties)
                .addAnnotatedClass(domain.Player.class)
                .addAnnotatedClass(domain.Alegere.class)
                .addAnnotatedClass(domain.Joc.class)
                .addAnnotatedClass(domain.Configuratie.class)
                .buildSessionFactory();
        return sessionFactory;
    }

    public static void closeSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}

