package com.kodewala.exception2;

public class Driver {
  
	public static void main(String[] args) {
		Account account = new Account();
		String accNo = null;
		account.doActivateAcc(accNo);
	}
}
 class Account{
	 void doActivateAcc(String accNo) {
		 System.out.println("Account.doActivated()START");
		 validateAccDetails(accNo);
		 
		 System.out.println("Account.doActivateAcc()END");
	 }
	 private boolean validateAccDetails(String accNo) {
		 System.out.println("Account.validateDetails()START");
		 Boolean isValid = accNo.startsWith("SBI");
		 System.out.println("Account.validateAccountDetails()END");
		 return isValid;
	 }
 }