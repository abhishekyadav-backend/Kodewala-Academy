package com.kodewala.interfacetype2.pratice;

public class TestPaymentProcessor {

	public void process(Object payment) {

		if (payment instanceof IApprovedPayment) {

			if (payment instanceof UPIPayment) {

				UPIPayment upi = (UPIPayment) payment;
				upi.processpayment();

			} else if (payment instanceof CreditCardPayment) {

				CreditCardPayment card = (CreditCardPayment) payment;
				card.processPayment();
			}

		} else {

			System.out.println("Payment rejected: Unapproved payment type");
		}
	}

	public static void main(String[] args) {

		TestPaymentProcessor processor = new TestPaymentProcessor();

		UPIPayment upi = new UPIPayment("TXN101", 5000);
		CreditCardPayment card = new CreditCardPayment("TXN102", 8000);
		UnknownPayment unknown = new UnknownPayment("TXN103", 3000);

		processor.process(upi);
		processor.process(card);
		processor.process(unknown);
	}
}