package com.kodewala.functional.pratice1;

public class ElectricityApplication {
 public static void main(String[] args) {
	

	IElectricityBill b1 = ( units)-> 
	{
	
		 if (units<100) {
			return units*2;
		} 
		 else if (units<=200) {
			return units*3;
		} 
		 else {
			 
		   return units*5;	
		}
	};
	
	System.out.println("Bill for 80 units:Rs."+b1.calculateBill(150));
	
	System.out.println("Bill for 150 units:Rs."+b1.calculateBill(150));
	
	System.out.println("Bill for 250 units:Rs."+b1.calculateBill(250));
  }
}