package service;
import dao.MemberDAO;
import Hibernate.Hibernate.LibraryManagementSystem.Member;
import Hibernate.Hibernate.LibraryManagementSystem.DAOImpl.MemberDAOImpl;
public class MemberService {

    MemberDAO dao = new MemberDAOImpl();

    public void register(Member m) {
        dao.add(m);
    }

    public boolean isValid(int id) {
        return dao.get(id) != null;
    }
}
