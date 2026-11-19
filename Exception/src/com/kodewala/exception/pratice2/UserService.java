package com.kodewala.exception.pratice2;

public class UserService {

	public void registerUser(String name, String email) {
		System.out.println("User registraction started");

		if (name == null) {
			throw new NullPointerException("Customer name cannot be null");
		}
		if (email == null) {
			throw new NullPointerException("Email cannot be null");
		}
		if (!email.contains("@")) {
			throw new IllegalArgumentException("Invalid email address");
		}
		System.out.println("User registered sucessfully");
		System.out.println("Customer name:" + name);
		System.out.println("Customer email:" + email);
	}
}
