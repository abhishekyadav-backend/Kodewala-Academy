package com.kodewala.inte.pratice;

public class CardPayment implements Payment {
	@Override
	public void pay(int amount) {
		System.out.println("Payment through card:" + amount);
	}
}
