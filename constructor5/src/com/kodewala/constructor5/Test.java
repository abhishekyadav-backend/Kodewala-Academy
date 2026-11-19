package com.kodewala.constructor5;

public class Test extends Hotstar {

	String otp;

	public Test(String name, int id, String password, String otp) {
		super(name, id, password);
		this.otp = otp;

	}

	void details() {
		System.out.println("long Successful");
		System.out.println("User Name: " + name);
		System.out.println("User Id: " + id);
		System.out.println("User Pssword: " + password);
		System.out.println("User OTP: " + otp);
	}

}
