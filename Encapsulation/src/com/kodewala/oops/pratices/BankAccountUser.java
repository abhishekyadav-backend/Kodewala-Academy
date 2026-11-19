package com.kodewala.oops.pratices;

import javax.security.auth.login.AccountException;

import org.omg.CORBA.Current;

public class BankAccountUser {
public static void main(String[] args) {
	 BankAccount3 bankAccount3  = new BankAccount3();
	 
	 bankAccount3.deposite(5000);
	 bankAccount3.withdraw(2000);
	 bankAccount3.withdraw(4000);
	 System.out.println("Current Balance:"+bankAccount3.getBalance() );
}
}
