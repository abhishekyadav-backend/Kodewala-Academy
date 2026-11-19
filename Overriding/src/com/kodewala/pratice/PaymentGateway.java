package com.kodewala.pratice;

public class PaymentGateway {
  void processPayment() {
	  System.out.println("Process payment......");
  }
}
class StrinpePaymente extends PaymentGateway {
	void processPayment() {
		System.out.println("Payment processed using Stripe");
	}
}
class RazorPayment extends PaymentGateway{
	void processPayment() {
		System.out.println("Payment process using Razorpay");
	}
}