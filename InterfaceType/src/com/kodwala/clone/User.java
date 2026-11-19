package com.kodwala.clone;

public class User implements Cloneable {
 
	int userId;
	String userName;
	String email;
	public  User(int userId, String userName, String email) {
		
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		
		
		}
	@Override
	public	Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
	
	
}
