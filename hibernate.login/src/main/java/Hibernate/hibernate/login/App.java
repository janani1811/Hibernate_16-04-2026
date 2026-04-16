package Hibernate.hibernate.login;

import java.util.Scanner;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== USER SYSTEM =====");
            System.out.println("1. Sign Up");
            System.out.println("2. Sign In");
            System.out.println("3. Forgot Password");
            System.out.println("4. Update Password");
            System.out.println("5. Search User by ID");
            System.out.println("6. Delete User");
            System.out.println("7. Exit");
            
            System.out.println("Enter the Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    User u = new User();

                    System.out.print("Enter ID: ");
                    u.setId(sc.nextInt());

                    System.out.print("Enter Username: ");
                    u.setUsername(sc.next());

                    System.out.print("Enter Password: ");
                    u.setPassword(sc.next());

                    Transaction tx1 = session.beginTransaction();
                    session.save(u);
                    tx1.commit();

                    System.out.println("User Registered!");
                    break;

              
                case 2:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Enter Password: ");
                    String spass = sc.next();

                    User su = session.get(User.class, sid);

                    if (su != null && su.getPassword().equals(spass)) {
                        System.out.println("Login Successful!");
                    } else {
                        System.out.println("Invalid Credentials!");
                    }
                    break;

                
                case 3:
                    System.out.print("Enter ID: ");
                    int fid = sc.nextInt();

                    User fu = session.get(User.class, fid);

                    if (fu != null) {
                        System.out.println("Your Password: " + fu.getPassword());
                    } else {
                        System.out.println("User not found");
                    }
                    break;

                
                case 4:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    Transaction tx2 = session.beginTransaction();
                    User uu = session.get(User.class, uid);

                    if (uu != null) {
                        System.out.print("Enter New Password: ");
                        uu.setPassword(sc.next());
                        session.update(uu);
                        tx2.commit();

                        System.out.println("Password Updated!");
                    } else {
                        System.out.println("User not found");
                    }
                    break;

               
                case 5:
                    System.out.print("Enter ID: ");
                    int sid2 = sc.nextInt();

                    User su2 = session.get(User.class, sid2);

                    if (su2 != null) {
                        System.out.println("ID: " + su2.getId());
                        System.out.println("Username: " + su2.getUsername());
                    } else {
                        System.out.println("User not found");
                    }
                    break;

                
                case 6:
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();

                    Transaction tx3 = session.beginTransaction();
                    User du = session.get(User.class, did);

                    if (du != null) {
                        session.delete(du);
                        tx3.commit();
                        System.out.println("User Deleted!");
                    } else {
                        System.out.println("User not found");
                    }
                    break;

              
                case 7:
                    session.close();
                    factory.close();
                    System.out.println("Exit");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}