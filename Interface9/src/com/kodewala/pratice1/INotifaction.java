package com.kodewala.pratice1;

public interface INotifaction {
  
	default void sendEmail() {
		validateUser();
		System.out.println("Email Sent Successfully");
	}
	default void sendSMS() {
		validateUser();
		System.out.println("SMS Sent Successfully");
	}
	private void validateUser() {
		System.out.println("User Validate Successful");
	}
}
