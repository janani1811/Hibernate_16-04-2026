package Hibernate.hibernate.demo1;

import java.util.Scanner;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Update Price");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

             
                case 1:
                    Product p = new Product();

                    System.out.print("Enter ID: ");
                    p.setProductid(sc.nextInt());

                    System.out.print("Enter Name: ");
                    p.setProductname(sc.next());

                    System.out.print("Enter Price: ");
                    p.setPrice(sc.nextDouble());

                    Transaction tx1 = session.beginTransaction();
                    session.save(p);
                    tx1.commit();

                    System.out.println("Product Added");
                    break;

                    
                case 2:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();

                    Product sp = session.find(Product.class, sid);

                    if (sp != null) {
                        System.out.println("ID: " + sp.getProductid());
                        System.out.println("Name: " + sp.getProductname());
                        System.out.println("Price: " + sp.getPrice());
                    } else {
                        System.out.println("Record not found");
                    }
                    break;

             
                case 3:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();

                    Transaction tx2 = session.beginTransaction();
                    Product r = session.find(Product.class, did);

                    if (r != null) {
                        session.delete(r);
                        System.out.println("Deleted successfully");
                        tx2.commit();
                    } else {
                        System.out.println("Record not found");
                    }
                    break;

                
                case 4:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();

                    Transaction tx3 = session.beginTransaction();
                    Product up = session.get(Product.class, uid);

                    if (up != null) {
                        System.out.print("Enter new price: ");
                        up.setPrice(sc.nextDouble());

                        session.update(up);
                        System.out.println("Updated Successfully");
                        tx3.commit();
                    } else {
                        System.out.println("Not Found");
                    }
                    break;

                case 5:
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


        	
        	/*Product p = new Product();       #ADD PRODUCT
        	p.setProductid(104);
        	p.setProductname("marker");
        	p.setPrice(50);
        	Transaction tx=session.beginTransaction();
        	session.save(p);
        	tx.commit();
        	*/
             
        	/*
        	Transaction tx=session.beginTransaction();       #DELETE BY PRODUCT_ID
        	Product r = session.find(Product.class, 102);                 // find by ID

        	if (r != null) {
        	    session.delete(r);  
        	    System.out.println("Deleted successfully");
        	    tx.commit();
        	} else {
        	    System.out.println("Record not found");
        	}
        	*/
        	
        	/*                                           #UPDATE BY PRODUCT_ID
        	Transaction tx=session.beginTransaction();
        	Product  p=session.get(Product.class, 104);
	        if(p!=null)
	        {
	        	p.setPrice(1200);
	        	session.update(p);
	        	System.out.println("Updated Successfully");
	        	tx.commit();
	        }
	        else
	        {
	        	System.out.println("Not Found");
	        }
	        */
        	


        	
        	