package com.kodewala.string;

import java.security.PublicKey;

class AccountMgmt{ // This class can not become parent
	final int UPI_LIMIT = 100000;//constant in java
	
	 final void dosomething1()
	{
//error		UPI_LIMIT=200000;// able to change the values
	}
	 public void dosomething2()
	 {
		 // some func.........andriod
	 }
}
class Account extends AccountMgmt{
	@Override
	public void dosomething2()
	{

	}
	public class Driver{
		// error public static void main (String[]args) {
			
		}
	}
