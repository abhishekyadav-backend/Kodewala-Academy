package com.kodewala.pratice;

public class LoginSystem {
	void login(String username) {
		System.out.println("Username:" + username);
	}

	void login(String username, String password) {
		System.out.println("Username:" + username+"  "+ "and password:" + password);

	}

	public static void main(String[] args) {
		LoginSystem user = new LoginSystem();
             
		user.login("Abhishek");
		System.out.println("----------------");
		user.login("Abhishek","abhi1236");
	}
}
