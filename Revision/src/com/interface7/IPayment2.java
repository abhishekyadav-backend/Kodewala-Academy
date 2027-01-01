package com.interface7;

interface IPayment2 {

	void makePayment(double amount);
}

interface IRefund {

	void refundPayment(double amount);
}

interface ITransaction {
	void checkTransaction(String transactionId);
}

class PhonePe implements IPayment2, IRefund, ITransaction {

	@Override
	public void checkTransaction(String transactionId) {
		System.out.println("Transction ID:" + transactionId);
		System.out.println("Transction Status:SUCCESS");

	}

	@Override
	public void refundPayment(double amount) {
		System.out.println("Refund successful: " + amount);
	}

	@Override
	public void makePayment(double amount) {
		System.out.println("Payment successful: " + amount);
	}

	public static void main(String[] args) {

		PhonePe phonePe = new PhonePe();

		IPayment2 payment = phonePe;
		IRefund refund = phonePe;
		ITransaction transaction = phonePe;

		payment.makePayment(5000);
		refund.refundPayment(1000);
		transaction.checkTransaction("TXN101");
	}
}
