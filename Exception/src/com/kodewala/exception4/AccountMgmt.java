package com.kodewala.exception4;

public class AccountMgmt {
  
	void openAccount(String name,String address) {
		
		System.out.println("Account.openAccount()START");
		
		activeAccount("758675875");
		
		System.out.println("AccountMgmt.openAccount()END");
		
	}
	private void activeAccount(String accNo) {
		System.out.println("Account.activeAccount()START");
		try {
			checkAccountStatus(null);
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		System.out.println("Account.activeAccount()END");
		
	}
	private boolean checkAccountStatus(String accNo)throws Exception
	{
		try {
			accNo.startsWith("SBI");  //NPE ---->risky code
		}
		catch (NullPointerException e) {
			
			throw new Exception("Account number is not starting with SBI");
		} 
		return false;
	}
}
