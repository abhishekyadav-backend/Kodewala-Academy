package com.kodewala.inheritance;

public class ElectronicProduct extends Product {
     private static String status;
	 boolean isWarranty;
     int warrantyINYears;
     
	 public ElectronicProduct(String productname, String description, int quantity, String status, boolean isWarranty,
			int warrantyINYears) {
		super(productname, description, quantity,status );
		this.isWarranty = isWarranty;
		this.warrantyINYears = warrantyINYears;
	 }
	 public void viewElectronicProductDetails() {
		 System.out.println(productname);
		 System.out.println(description);
		 System.out.println(quantity);
		 System.out.println(status);
		 
		 System.out.println(isWarranty);
		 System.out.println(warrantyINYears);
		 
		 
	}
}
