package dao;

import Hibernate.Hibernate.LibraryManagementSystem.Member;

public interface MemberDAO {
	void add(Member m);
    Member get(int id);

}
