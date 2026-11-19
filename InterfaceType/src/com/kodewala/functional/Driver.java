package com.kodewala.functional;

public class Driver {
	public static void main(String[] args) {
      
		IAccount3 account3 = (name,add,amt)->
		{
			System.out.println("Opening Account....for:"+name);
			return "Account Opened";
		};
		  account3.openAccount("kodewala","BTM Banglore", 100);
	}
}
