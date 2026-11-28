package com.kodewala.string;

public class Employee2 {

	public static void main(String[] args) {

		String firstName = "Abhishek";
		String lastName = "Yadav";
		String fullName = firstName + lastName;
		

		System.out.println("firstName == lastName:" + (firstName == lastName));
		System.out.println("firstName.equals(lastName):" + (firstName.equals(lastName)));
		System.out.println(fullName);
	}
}
