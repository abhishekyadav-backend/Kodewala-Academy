package com.kodewala.interfacetype2.pratice;

public class OfflineTranscation {
      
	private int transactionId;
	private double amount;
	public OfflineTranscation(int transactionId, double amount) {
		super();
		this.transactionId = transactionId;
		this.amount = amount;
	}
	public void displayTransaction() {
		System.out.println("Transaction ID:"+transactionId);
		System.out.println("Transaction Amount:"+amount);
	}
}
