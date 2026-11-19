package com.kodewala.pratice1;

public class UPIPayment implements IPayment {
	@Override
	public void pay(int amount) {
      
	System.out.println("Payment using UPI");
	System.out.println("Payment amount"+amount);
	}
}
