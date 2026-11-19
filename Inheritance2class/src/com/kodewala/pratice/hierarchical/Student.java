package com.kodewala.pratice.hierarchical;

public class Student extends Person {
	int rollNumber;

	public Student(String name, int rollNumber) {
		super(name);
		this.rollNumber = rollNumber;
	}

	public void displayStudent() {
		displayName();
		System.out.println("Roll number:" + rollNumber);
	}
}
