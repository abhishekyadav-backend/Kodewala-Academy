package com.kodewala.interfacetype2.pratice;

public class UnknownPayment {
   String transactionId;
   double amount;
   public UnknownPayment(String transactionId, double amount) {
	
	this.transactionId = transactionId;
	this.amount = amount;
   }
   public void processpayment() {
	   System.out.println("Unkown Payment Process:"+transactionId);
   }
}
