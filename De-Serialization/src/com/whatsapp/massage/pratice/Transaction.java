package com.whatsapp.massage.pratice;

import java.io.Serializable;

public class Transaction implements Serializable {

	private static final long serialVersionUID = 1L;
	private String transactionId;
	private String accountHolder;
	private double amount;
	private transient String pin;
	private static String bankName = "HDFC";

	public Transaction(String transcationId, String accountHolder, double amount, String pin) {
		super();
		this.transactionId = transcationId;
		this.accountHolder = accountHolder;
		this.amount = amount;
		this.pin = pin;
	}

	public String getTransactionId() {
		return transactionId;

	}

	public String getAccountHolder() {
		return accountHolder;

	}

	public double getamount() {
		return amount;

	}

	public String getpin() {
		return pin;
	}
	public static String getBankname() {
		return bankName;
		
	}
}
