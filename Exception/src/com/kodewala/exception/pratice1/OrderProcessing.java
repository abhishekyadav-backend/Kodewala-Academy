package com.kodewala.exception.pratice1;

public class OrderProcessing {
	public static void main(String[] args) {
       
		String customerName = "Abhishek";
		int [] orderIds = {101,102,103};
		int amount = 500000;
		
		try {
			
			System.out.println("Order Processing START");
			System.out.println(customerName.length());
		
		try {
			int result = amount/0;
			}
		catch (ArithmeticException e) {
			System.out.println("Payment calculate failed");
		}
		
			System.out.println(orderIds[5]);
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalide order ID");
		}
		System.out.println("Order Processing END");
 }
}