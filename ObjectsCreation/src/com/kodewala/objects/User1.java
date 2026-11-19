package com.kodewala.objects;

public class User1 {
	String username;
	String userId;
	String mobileNumber;
	// static block will get executed just after the class loading.
	static {
		System.out.println("I am in static init block");
	}

	public User1(String username, String userId, String mobileNumber) {
		super(); // either super or this 
		System.out.println("User.user(String username,userId,user mobileNumber).....construcor");
		this.username = username;
		this.userId = userId;
		this.mobileNumber = mobileNumber;

	}

}
