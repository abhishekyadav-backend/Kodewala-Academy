package com.kodewala.interfacetype2.pratice;

public class TransactionProcessor {

	private static final String OfflineTranscation = null;

	public void processTransaction(Object transaction) {

		if (transaction instanceof IValidTransaction) {
			System.out.println("Valide Transaction Detected");

			if (transaction instanceof OnlineTransaction) {
				OnlineTransaction onlineTransaction = (OnlineTransaction) transaction;

				onlineTransaction.displayTransaction();
			}
		} else {
			System.out.println("Invalid Transaction");
		}
	}

	public static void main(String[] args) {
		TransactionProcessor processor = new TransactionProcessor();

		OnlineTransaction onlineTransaction = new OnlineTransaction(101, 222220);

		processor.processTransaction(onlineTransaction);
		processor.processTransaction(OfflineTranscation);
	}
}
