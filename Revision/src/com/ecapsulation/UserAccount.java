package com.ecapsulation;

public class UserAccount {

	private String username;
	private String password;

	public String getusername() {
		return username;
	}

	public void setusername(String password) {
		this.username = username;
	}

	public void setPassword(String password) {
		if (password != null && password.length() >= 8) {
			this.password = password;
		} else {
			System.out.println("Password must be at 8 characters");
		}

	}

	public boolean checkPassword(String input) {

		return password != null && password.equals(input);
	}

	public static void main(String[] args) {

		UserAccount u = new UserAccount();

		u.setusername("Abhi");
		u.setPassword("abc");
		u.setPassword("Java@12233");

		System.out.println("Username:" + u.getusername());
		System.out.println("Correct Password:" + u.checkPassword("Java@12233"));
		System.out.println("Wrong password:" + u.checkPassword("hello1233"));
	}
}
