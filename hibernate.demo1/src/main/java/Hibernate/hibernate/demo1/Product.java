package Hibernate.hibernate.demo1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ProductData")    //automatically product table will be created in background 
                              //if we want to change table name we use this  annothation table
public class Product {
	
	@Id
	int productid;                     //created as primary key
	
	@Column
	String productname;             //column annotation is optional because,
	
	double price;                  // by default others will be created as column

	
	
	
	public Product() {
		super();
	}

	public Product(int productid, String productname, double price) {
		super();
		this.productid = productid;
		this.productname = productname;
		this.price = price;
	}

	public int getProductid() {
		return productid;
	}

	public void setProductid(int productid) {
		this.productid = productid;
	}

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	
	
	
	
	

}
