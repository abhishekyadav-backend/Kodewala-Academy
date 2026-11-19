package com.kodewala.pratice2;

public class TestPayment {
	public static void main(String[] args) {
		Payment[] payments = { new UPIPayment(), new CardPayment() };

		for (Payment payment : payments) {
			payment.pay();
		}
	}
}
