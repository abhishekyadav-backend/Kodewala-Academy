package com.kodewala.inheritance.pratice;

public class Person {
	String name;
	int age;

	void displayPersonDetails() {
      System.out.println("Name:"+name);
      System.out.println("Age:"+age);
	}
}

class Student extends Person {
	int rollNumber;
	String course;
	
	void displayStudentDetails() {
		System.out.println("RollNumber:"+rollNumber);
		System.out.println("Course:"+course);
	}
}