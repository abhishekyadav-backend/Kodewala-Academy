package com.kodewala.pratice1;

import javax.management.InstanceAlreadyExistsException;

public interface ITransaction {
	default void processTransaction() {
		validateTransaction();
		System.out.println("Transaction Processed Successfully");
	}

	private void validateTransaction() {

		System.out.println("Validating Transaction...");
	}

	static void auditTranssaction() {
      checkTransactionRules();
		System.out.println("Transaction Audit Completed");
	}

	private static void checkTransactionRules() {
		System.out.println("Checking Transaction Rules-----");
	}
}
