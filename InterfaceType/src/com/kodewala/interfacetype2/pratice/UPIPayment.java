package com.kodewala.interfacetype2.pratice;

public class UPIPayment implements IApprovedPayment {

	String transacationId;
	double amount;

	public UPIPayment(String transacationIdString, double amount) {
		super();
		this.transacationId = transacationIdString;
		this.amount = amount;
	}

	public void processpayment() {
		System.out.println("UPI Payment Process:" + transacationId);
		System.out.println("Amount:" + amount);
		System.out.println();
	}
}
