package com.kodewala.inte.pratice;

public class Main {
	public static void main(String[] args) {
		Payment upi = new UPIPayment();
		upi.pay(2000);

		CardPayment cardPayment = new CardPayment();
		cardPayment.pay(5000);
	}
}
