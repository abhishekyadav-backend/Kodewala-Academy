package com.kodwala.clone;

public class AccountService {
   
	public BankAccount clonAccount(BankAccount account)throws CloneNotSupportedException{
		
		return (BankAccount)account.clone();
	}
}
