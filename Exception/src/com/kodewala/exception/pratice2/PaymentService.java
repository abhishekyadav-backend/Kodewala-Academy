package com.kodewala.exception.pratice2;

public class PaymentService {
  
	public void processPayment(int amount) {
		System.out.println("Payment processing started");
		int result = 1000/amount;
		System.out.println("Payment processed successfuly");
	} 
	
	
}
