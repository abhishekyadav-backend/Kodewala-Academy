package com.kodewala.exception.pratice3;

public class PaymentDriver {

	public static void main(String[] args) {

		PaymentService service = new PaymentService();

		String amount = "60000";

		try {
			service.processPayment(amount);
			
		} catch (NumberFormatException e) {
			System.out.println("Please enter a valid numberic amount");
			
		} catch (IllegalArgumentException e) {
			
			System.out.println(e.getMessage());
			
		} finally {
			System.out.println("Payment processing completed");
		}
	}
}
