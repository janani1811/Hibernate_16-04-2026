package service;

import Hibernate.Hibernate.LibraryManagementSystem.Book;
import Hibernate.Hibernate.LibraryManagementSystem.DAOImpl.BookDAOImpl;
import java.util.*;
import dao.BookDAO;



public class BookService {

    BookDAO dao = new BookDAOImpl();

    public void add(Book b) { dao.add(b); }

    public Book search(int id) { return dao.get(id); }

    public void delete(int id) {
        Book b = dao.get(id);
        if (b != null) dao.delete(b);
    }

    public void update(int id, double price) {
        Book b = dao.get(id);
        if (b != null) {
            b.setPrice(price);
            dao.update(b);
        }
    }

    public void updateStatus(Book b) {
        dao.update(b);
    }

}
