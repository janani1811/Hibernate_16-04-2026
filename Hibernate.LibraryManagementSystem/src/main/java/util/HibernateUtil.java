package util;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import Hibernate.Hibernate.LibraryManagementSystem.Book;
import Hibernate.Hibernate.LibraryManagementSystem.Member;


public class HibernateUtil {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Book.class)
                .addAnnotatedClass(Member.class)
                .buildSessionFactory();
    }

    public static SessionFactory getFactory() {
        return factory;
    }
}