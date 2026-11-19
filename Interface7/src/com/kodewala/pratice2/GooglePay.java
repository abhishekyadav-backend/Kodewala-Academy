package com.kodewala.pratice2;

public class GooglePay implements IPayment {

	@Override
	public void pay(int amount) {
		System.out.println("Payment sucessful");
		System.out.println("Payment amount "+ amount);

	}
	public static void main(String[] args) {
		GooglePay obj = new GooglePay();
		 obj.pay(10000);
	}

}
