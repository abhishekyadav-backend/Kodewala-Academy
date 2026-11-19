package com.kodwala.clone;

public class AdminUser implements IAdmin {
   
	int userId;
	String userName;
	public AdminUser(int userId, String userName) {
		super();
		this.userId = userId;
		this.userName = userName;
	}
	
}
