package Hibernate.Hibernate.LibraryManagementSystem.DAOImpl;

import java.util.List;

import Hibernate.Hibernate.LibraryManagementSystem.Book;
import dao.BookDAO;
import util.HibernateUtil;

import org.hibernate.*;


public class BookDAOImpl implements BookDAO {

    public void add(Book b) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(b);
        tx.commit();
        s.close();
    }

    public Book get(int id) {
        Session s = HibernateUtil.getFactory().openSession();
        Book b = s.get(Book.class, id);
        s.close();
        return b;
    }

    public void update(Book b) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.update(b);
        tx.commit();
        s.close();
    }

    public void delete(Book b) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.delete(b);
        tx.commit();
        s.close();
    }

    
}