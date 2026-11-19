package com.kodewala.pratice.hierarchical;

public class Person {
	String name;

	public Person(String name) { 
		this.name = name;
		System.out.println("Person Construct called");
	}

	public void displayName() {
		System.out.println("Name:" + name);
	}
}
