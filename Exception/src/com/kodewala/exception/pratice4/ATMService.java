package com.kodewala.exception.pratice4;

public class ATMService {

	public void withdraw(ATM atm, double amount) {
		try {

			if (amount <= 0) {
				throw new IllegalArgumentException("Invalid withdrawal amount");
			}
			if (amount > atm.balance) {
				throw new ArithmeticException("Insufficient Balance");
			}
			atm.balance = atm.balance - amount;

			System.out.println("withdrwal Successful");
			System.out.println("Remaining Balance:" + atm.balance);

		} catch (IllegalArgumentException e) {
			System.out.println("Transacction Faild:" + e.getMessage());

		} catch (ArithmeticException e) {
			System.out.println("Transaction faild:" + e.getMessage());
		}
	}

public static void main(String[] args) {
	
	ATM atm =  new ATM();
	
	ATMService service  = new ATMService();
	service.withdraw(atm, 2000);
  }
}