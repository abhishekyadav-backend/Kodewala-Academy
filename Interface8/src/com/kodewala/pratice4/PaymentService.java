package com.kodewala.pratice4;

public class PaymentService {
	public static void main(String[] args) {
       
		
		// Runtime polymorphism
		IPayment payment = new GooglePay();

		payment.processPayment(50000);
		System.out.println("Transaction Fee:" + IPayment.calculateTransactionFee(50000));
		
		System.out.println();
		
		payment = new PhonePe();
		payment.processPayment(3000);
		System.out.println();
		 
		// refund using interface referance
		IRefund refund  = new GooglePay();
		
		refund.processRefund(1000);
		System.out.println();
		
		// Tranasaction detail
		ITransaction transaction = new PhonePe();
		transaction.getTransactionDetails();
		transaction.transactionStatus();
	}
}
