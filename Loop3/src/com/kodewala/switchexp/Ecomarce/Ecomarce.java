package com.kodewala.switchexp.Ecomarce;

public class Ecomarce {
 public  void discount(String type,int discount) {
	 switch(type) {
	 case "Gold":
		 
		 System.out.println("Discount 20%: ");
		 break;
	 case"Silver":
		 System.out.println("Discount 10%: ");
		 break;
	 case"Regular":
		 System.out.println("Discount 5% : ");
		 break;
		 
	 }
 }
}
