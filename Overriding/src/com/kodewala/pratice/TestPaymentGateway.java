package com.kodewala.pratice;

public class TestPaymentGateway {
  public static void main(String[] args) {
	
	  PaymentGateway paymentGateway1 = new StrinpePaymente();
	    paymentGateway1.processPayment();
	    
	    PaymentGateway paymentGateway2 = new RazorPayment();
	    paymentGateway2.processPayment();
}
}
