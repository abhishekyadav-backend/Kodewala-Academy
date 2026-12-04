package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class BankLogin {

	public static void main(String[] args) {

		Set<String> customerlogin = new HashSet<>();

		customerlogin.add("C101");
		customerlogin.add("C102");
		customerlogin.add("C103");
		customerlogin.add("C104");
		customerlogin.add("C105");

		System.out.println("Logged in Customer:" + customerlogin);

		boolean isLoggedIn = customerlogin.contains("103");
		System.out.println("Is C103 logged in?" + customerlogin);

		customerlogin.remove("C102");
		System.out.println("After logout:" + customerlogin);

		System.out.println("Total logged-incustomer:" + customerlogin.size());
	}
}
