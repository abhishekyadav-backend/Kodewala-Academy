package com.kodewala.constructors4;

public class Hotstar {

	String name;
	String type;
	String country;

	Hotstar(String _name, String _type, String _country) {
		this.name = _name;
		this.type = _type;
		this.country = _country;
	}

	public Hotstar() {
		this("user1234698", "guest_user", "IN");
	}

}
