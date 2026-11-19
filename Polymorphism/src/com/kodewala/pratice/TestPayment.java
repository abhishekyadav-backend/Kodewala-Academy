package com.kodewala.pratice;

public class TestPayment {
	public static void main(String[] args) {
		Payment p1 = new UPIPayment();
		p1.pay();
		Payment p2 = new CardPayment();
		p2.pay();
	}
}
