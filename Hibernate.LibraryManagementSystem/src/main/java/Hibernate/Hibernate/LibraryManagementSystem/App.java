package Hibernate.Hibernate.LibraryManagementSystem;


import java.util.*;

import service.BookService;
import service.MemberService;


public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookService bs = new BookService();
        MemberService ms = new MemberService();

        while (true) {
        	System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Member Login");
            System.out.println("3. New Member Registration");
            System.out.println("4. Exit");

            System.out.println("Enter the Choice:");
            int choice = sc.nextInt();

            switch (choice) {
            
            case 1:
            System.out.print("Enter Admin Username: ");
            String user = sc.next();

            System.out.print("Enter Password: ");
            String pass = sc.next();

            if (user.equals("admin") && pass.equals("admin")) {

                while (true) {

                    System.out.println("\n--- ADMIN MENU ---");
                    System.out.println("1. Add Book");
                    System.out.println("2. Remove Book");
                    System.out.println("3. Update Book");
                    System.out.println("4. Search Book");
                    System.out.println("5. Logout");
                    
                    System.out.print("Enter choice: ");
                    int ch = sc.nextInt();
                    switch (ch) {
                    
                    case 1:
                        Book b = new Book();

                        System.out.print("Enter Book ID: ");
                        b.setBookId(sc.nextInt());
                        System.out.print("Enter Book Name: ");
                        b.setBookName(sc.next());
                        System.out.print("Enter Author Name: ");
                        b.setAuthorName(sc.next());
                        System.out.print("Enter Price: ");
                        b.setPrice(sc.nextDouble());
                        b.setStatus("Available");
                        bs.add(b);
                        System.out.println("Book Added Successfully!");
                        break;
                        
                    case 2:
                        System.out.print("Enter Book ID to remove: ");
                        bs.delete(sc.nextInt());
                        System.out.println("Book Removed");
                        break;
                        
                     case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter New Price: ");
                        double price = sc.nextDouble();
                        bs.update(id, price);
                        System.out.println("Updated Successfully");
                        break;
                     
                     case 4:
                        System.out.print("Enter Book ID: ");
                        Book sb = bs.search(sc.nextInt());
                        if (sb != null)
                            System.out.println("Name: " + sb.getBookName() +
                                    " | Status: " + sb.getStatus());
                        else
                            System.out.println("Book Not Found");
                        break;
                        
                     case 5:
                         System.out.println("Logging out");
                         break;
                 }

                 if (ch == 5) break;
             }

         } 
         else {
             System.out.println("Invalid Admin Login!");
         }
         break;
         
         
         case 2:
             System.out.print("Enter Member ID: ");
             int mid = sc.nextInt();

                if (!ms.isValid(mid)) {
                    System.out.println("You are not registered!");
                    break;
                }

                while (true) {
                	System.out.println("\n--- MEMBER MENU ---");
                    System.out.println("1. Issue Book");
                    System.out.println("2. Return Book");
                    System.out.println("3. Search Book");
                    System.out.println("4. Logout");
                    
                    System.out.print("Enter choice: ");
                    int ch = sc.nextInt();

                    switch (ch) {
                    case 1:
                        System.out.print("Enter Book ID to issue: ");
                        Book ib = bs.search(sc.nextInt());

                        if (ib != null && "Available".equalsIgnoreCase(ib.getStatus()))
                        {
                            ib.setStatus("Issued");
                            bs.updateStatus(ib);
                            System.out.println("Book Issued Successfully!");
                        } else {
                            System.out.println("Book Not Available");
                        }
                     
                    case 2:
                        System.out.print("Enter Book ID to return: ");
                        Book rb = bs.search(sc.nextInt());

                        if (rb != null) {
                            rb.setStatus("Available");
                            bs.updateStatus(rb);
                            System.out.println("Book Returned Successfully!");
                        }
                        break;
                        
                    case 3:
                        System.out.print("Enter Book ID: ");
                        Book sb = bs.search(sc.nextInt());

                        if (sb != null)
                            System.out.println("Name: " + sb.getBookName() +
                                    " | Status: " + sb.getStatus());
                        else
                            System.out.println("Book Not Found");
                        break;
                        
                    case 4:
                        System.out.println("Logging out");
                        break;
                }

                if (ch == 4) break;
            }
            break;
            
         case 3:
             Member m = new Member();
             System.out.print("Enter Member ID: ");
             m.setMemberId(sc.nextInt());
             System.out.print("Enter Name: ");
             m.setMemberName(sc.next());
             System.out.print("Enter Phone Number: ");
             m.setPhone(sc.next());
             ms.register(m);
             System.out.println("Registration Successful!");
             break;
             
         case 4:
             System.out.println("Exiting Library Management System");
             System.exit(0);
     }
 }
}
}

                        
                    
                    
                 