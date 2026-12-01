package com.kodewala.ecapsulation;

public class Student3 {

	private final int rollNo;
	private String name;
	private int marks;

	public Student3(int rollNo, String name, int marks) {
		this.rollNo = rollNo;
		this.name = name;
		setMarks(marks); // reuse the setter so validation runs here too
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
		if (marks < 0 || marks > 100) {
			throw new IllegalArgumentException("Marks must be between 0 and 100, but got: " + marks);
		}
		this.marks = marks;
	}
}