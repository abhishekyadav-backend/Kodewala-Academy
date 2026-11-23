package com.kodewala.exception.pratice4;

public class PaymentService {
 
	public void processPayment(Payment payment) {
		 
		try {
		if (payment.paymentAmount <=0 ) {
			  throw new  IllegalArgumentException("Invalid payment amount");
		} 
		if (payment.paymentAmount > 50000) {
			throw new ArithmeticException("Payment limit exceeded");
		} 
		System.out.println("CUstomer Name:"+payment.customerName);
		System.out.println("Payment Amount :"+payment.paymentAmount);
		System.out.println("Payment Successful");
		
	} catch(IllegalArgumentException e) {
		 
		System.out.println("Payment Failed:"+e.getMessage());
	} catch(ArithmeticException e) {
		System.out.println("Payment Failed:"+e.getMessage());
	} finally {
		System.out.println("Payment transcation complted");
	}
}
	public static void main(String[] args) {
		 Payment payment = new Payment();
		 
		 payment.customerName  = "Abhishek";
		 payment.paymentAmount = 25000;
		 
		 PaymentService service = new PaymentService();
		 
		 service.processPayment(payment);
		 
	}
}