package com.kodewala.exception.pratice3;

public class AccountDriver {
 
	public static void main(String[] args) {
		
		AccountService service = new AccountService();
		
		int balance = 10000;
		int amount = 3000;
		
		try {
			service.withdraw(balance, amount);
		} catch (InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("Bank transcation complted");
		}
	}
}
