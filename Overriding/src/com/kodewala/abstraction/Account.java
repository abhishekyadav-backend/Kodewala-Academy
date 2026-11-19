package com.kodewala.abstraction;

public class Account {
   public String openAccount(String name, int intBal) {
	   // some...100 line of code---->x
	   System.out.println("Account.openAccount");
	   return "some String";
   }
}
class SavingAccount extends Account
{ 
	//1. Method name should be same
	//2. type ,order and Number of args should be same
	//3. Return type should be same except covariant
	//4. Access modifier---->should be same or widen(public -->public,protected -->protected or public)
	@Override// you are telling compiler that i am overriding the method.please check all the rules
	public String openAccount(String _name, int _intBal) {
		//200line of the code --->x+1
		System.out.println("SavingAccount.openAccount()............");
		return "Some other string";
	}
}