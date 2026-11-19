package com.kodewala.exception.pratice3;

public class ATMDriver {
   
	public static void main(String[] args) {
		ATMService service = new ATMService();
		
		int pin = 7564;
		try {
			service.validatepin(pin);
		}catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("ATM Session Completed");
		}
	}
}
