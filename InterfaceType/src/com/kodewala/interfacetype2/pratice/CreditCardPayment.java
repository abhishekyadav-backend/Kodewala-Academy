package com.kodewala.interfacetype2.pratice;

public class CreditCardPayment implements IApprovedPayment{
   String transactionId;
   double amount;
   
   public CreditCardPayment(String transactionId, double amount) {
	super();
	this.transactionId = transactionId;
	this.amount = amount;
   }
   public void processPayment() {
	   System.out.println("Credit Card Payment: "+transactionId);
	   System.out.println("Amount:"+amount);
	   System.out.println();
   }
}
