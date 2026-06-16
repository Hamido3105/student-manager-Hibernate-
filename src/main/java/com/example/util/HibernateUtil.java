package com.example.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil = remplace DBConnection
 * Fournit une SessionFactory partagée dans toute l'application
 */
public class HibernateUtil {

    // Une seule SessionFactory pour toute l'application (Singleton)
    private static final SessionFactory SESSION_FACTORY;

    static {
        try {
            // Lit hibernate.cfg.xml et crée la SessionFactory
            SESSION_FACTORY = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Erreur création SessionFactory : " + e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}