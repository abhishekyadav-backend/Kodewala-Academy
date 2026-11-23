package com.kodewala.exception.pratice4;

public class AccountRepository {

	public void getAccountDetails() {
		
		System.out.println("Repository:Fetching account deatils");
		
		throw new RuntimeException("Acount details not found in database");
	}
}
