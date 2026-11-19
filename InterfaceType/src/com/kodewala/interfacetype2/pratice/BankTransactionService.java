package com.kodewala.interfacetype2.pratice;

public class BankTransactionService  {
   
public void processTransaction(Object account) {
	if (account instanceof IFraundChecked) {
		System.out.println("Account Verified");
		System.out.println("Transaction Allowed");
	}else {
		System.out.println("Account not verified");
		System.out.println("Transaction rejected");
	}
}	

	public static void main(String[] args) {
		BankTransactionService service = new BankTransactionService();
		
		VerifiedAccount v1 = new VerifiedAccount(101, "Abhishek",5000);
		
		UnverifiedAccount u1  = new UnverifiedAccount(102,"Rahul", 30000);
		
		service.processTransaction(v1);
		System.out.println();
		service.processTransaction(u1);
	}
}
