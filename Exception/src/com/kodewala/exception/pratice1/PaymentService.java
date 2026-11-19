package com.kodewala.exception.pratice1;

public class PaymentService {
	public static void main(String[] args) {
		System.out.println("Payment Processing START");

		String paymentId = "PAY101";

		int[] transactionIds = { 101, 102, 103 };
		int amount = 5000;

		try {
			System.out.println(paymentId.length());
			int result = amount / 0;
			System.out.println("transactionId[5]");

		} catch (ArithmeticException e) {

			System.out.println("Payment amount calculate failed");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid transcation ID index");
		} catch (NullPointerException e) {
			System.out.println("Payment ID is missing ");
		}
		System.out.println("Payment Processing END");
	}
}