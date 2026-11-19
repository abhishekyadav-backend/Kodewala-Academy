package com.kodewala.pratice4;

public interface ITransaction {
     
	void getTransactionDetails();
	default void transactionStatus() {
		System.out.println("Transaction Completed");
	}
}
