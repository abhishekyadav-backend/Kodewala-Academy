package com.kodewala.inte.pratice;

public class UPIPayment implements Payment {
	@Override
	public void pay(int amount) {
    System.out.println("Payment through UPI:"+amount);
	}
}
