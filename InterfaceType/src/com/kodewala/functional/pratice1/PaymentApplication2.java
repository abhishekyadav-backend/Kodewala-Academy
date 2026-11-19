package com.kodewala.functional.pratice1;

public class PaymentApplication2 {

	public static void main(String[] args) {
		IPayment2 creditCardIPayment2 = (amount) -> {
			System.out.println("Credit Card Payment:" + amount);
		};
		IPayment2 upiIPayment2 = (amount) -> {
			System.out.println("UPI Payment:" + amount);
		};
		creditCardIPayment2.processpayment(50000);
		upiIPayment2.processpayment(25000);
	}
}
