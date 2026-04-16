package dao;

import Hibernate.Hibernate.LibraryManagementSystem.Book;
import java.util.*;

public interface BookDAO {
	void add(Book b);
    Book get(int id);
    void update(Book b);
    void delete(Book b);

}
