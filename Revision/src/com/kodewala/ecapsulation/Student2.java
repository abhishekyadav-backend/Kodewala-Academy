package com.kodewala.ecapsulation;

public class Student2 {

	private final int rollNo;
	private String name;
	private int marks;

	public Student2(int rollNo, String name, int marks) {

		this.rollNo = rollNo;
		this.name = name;
		this.marks = marks;
	}

	public int getRollNo() {

		return rollNo;
	}

	public String getName() {

		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMarks() {

		return marks;
	}

	public void setMarks(int marks) {

	}
}
