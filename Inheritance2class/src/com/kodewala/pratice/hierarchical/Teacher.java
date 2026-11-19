package com.kodewala.pratice.hierarchical;

public class Teacher extends Person {
	String subject;

	public Teacher(String name, String subject) {
		super(name);
		this.subject = subject;
	}

	public void displayTeacher() {
		displayName();
		System.out.println("Subject:" + subject);
	}
}