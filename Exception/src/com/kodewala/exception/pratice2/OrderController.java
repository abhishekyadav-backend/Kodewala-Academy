package com.kodewala.exception.pratice2;

public class OrderController {
 
	public static void main(String[] args) {
		
		PaymentService service = new PaymentService();
		
		try {
			service.processPayment(0);
		}
		catch(ArithmeticException e) {
			System.out.println("Payment failed : Invalid amount");
		}
		System.out.println("Order processing complted");
	}
}
