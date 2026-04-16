package Hibernate.Hibernate.LibraryManagementSystem.DAOImpl;

import Hibernate.Hibernate.LibraryManagementSystem.Member;
import dao.MemberDAO;
import util.HibernateUtil;

import org.hibernate.*;


public class MemberDAOImpl implements MemberDAO {

    public void add(Member m) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(m);
        tx.commit();
        s.close();
    }

    public Member get(int id) {
        Session s = HibernateUtil.getFactory().openSession();
        Member m = s.get(Member.class, id);
        s.close();
        return m;
    }
}