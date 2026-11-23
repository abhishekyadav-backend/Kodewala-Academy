package com.kodewala.exception.pratice4;

public class UserService {

	public void registerUser(User user) {

		try {

			if (user.age < 0) {
				throw new IllegalArgumentException("Age cannot be negative");
			}

			System.out.println("User Registration Successful");
			System.out.println("User Age: " + user.age);

		} catch (IllegalArgumentException e) {

			System.out.println("Registration Failed: " + e.getMessage());

		}

	}

	public static void main(String[] args) {

		User user = new User();

		user.age = 1;

		UserService service = new UserService();

		service.registerUser(user);

	}
}
