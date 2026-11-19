package com.kodwala.clone;

public class TestAccount {
    
	public static void main(String[] args) throws CloneNotSupportedException {
		
		   // Original object
		BankAccount account1 = new BankAccount(1001,"Abhi",50000);
		
		// clone object
		
		AccountService service = new AccountService();
	
		BankAccount account2 = service.clonAccount(account1);
		
		System.out.println("original Account:");
		System.out.println("Account Number:"+account1.accountNumber);
		System.out.println("Account Holder:"+account1.accountHoldername);
		System.out.println("Balance:"+account1.balance);
		
		System.out.println("------------------------");
		
		System.out.println("\nCloned Account:");
		
		System.out.println("Account Number:"+account2.accountNumber);
		System.out.println("Account Holder:"+account2.accountHoldername);
		System.out.println("Balance:"+account2.balance);
	}
}
