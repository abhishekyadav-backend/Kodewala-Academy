package com.kodewala.pratice3;

public class Product {
   
	String productId;
	String productName;
	double price;
	
	 Product() {
		this("101");
		System.out.println("No-argument Constructor  Called");
	}
	 Product(String productId){
		 this(productId,"Unknow");
		 System.out.println("One-parameter Constructor called");
	 }
	  Product(String productId, String productName) {
		
		this.productId = productId;
		this.productName = productName;
		System.out.println("Two-parameter Constructor Called");
	 }
	   Product(String productId, String productName, double price) {
		
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		System.out.println("Three-parameter constructor called");
	  }
	  void displayProductDetails() {
		  System.out.println("product ID:"+productId);
		  System.out.println("Product Name:"+productName);
		  System.out.println("Price:"+price);
	  }
	 
}