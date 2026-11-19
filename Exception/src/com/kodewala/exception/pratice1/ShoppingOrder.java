package com.kodewala.exception.pratice1;


public class ShoppingOrder {
public static void main(String[] args) {
	

	String customerName = "Abhishek";
	int [] orderIds = {101,102,103};
	int  amount = 10000;
	String paymentMode = null;
	
	try {
		System.out.println("Order Processing STATR");
		System.out.println(customerName.length());
		
		try {
			 int payment = amount / 0;
		}
		catch (ArithmeticException e) {
			System.out.println("Payment calculate failed");
		}
		try {
			
			System.out.println(paymentMode.length());
		} 
		catch(NullPointerException e) {
			System.out.println("Payment mode is missing");
		}
		try {
			System.out.println(orderIds[5]);
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid order ID");
		}
		System.out.println("Order Processing END");
	}
	catch (Exception e) {
		System.out.println("Order processing failed");
	}
  }
}