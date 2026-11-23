package com.kodewala.exception.pratice4;

public class AccountController {
   
	public static void main(String[] args) {
		
		AccountService service = new AccountService();
		
		String accountNumber ="1234";
		
		try {
			service.validateAccount(accountNumber);
		}catch (InvalidAccountException e) {
			
			System.out.println("Account validation faild:"+e.getMessage());
		}
	}
}
