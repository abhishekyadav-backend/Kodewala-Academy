package com.interface7;

public interface IPayment {

	void makepayment(double amount);
}

class UPIPayment implements IPayment {

	@Override
	public void makepayment(double amount) {
		System.out.println("UPI Payment successful:" + amount);

	}

	public static void main(String[] args) {

		UPIPayment upi = new UPIPayment();

		IPayment payment = upi;
		payment.makepayment(5000);
	}
}