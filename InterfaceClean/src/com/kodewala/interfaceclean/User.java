package com.kodewala.interfaceclean;

public class User implements Cleanable {
	String username;
	String id;

	public User(String username, String id) {
		super();
		this.username = username;
		this.id = id;
	}

}
