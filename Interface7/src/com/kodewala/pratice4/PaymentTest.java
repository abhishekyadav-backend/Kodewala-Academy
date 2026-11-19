package com.kodewala.pratice4;

public class PaymentTest {

	public static void main(String[] args) {

		CreditCardPayment p1 = new CreditCardPayment();
		p1.makePayment(5000);
		p1.refundPayment(1000);

		System.out.println("--------------");
		UPIPayment p2 = new UPIPayment();
		p2.makePayment(20000);
		p2.refundPayment(5000);
	}
}
