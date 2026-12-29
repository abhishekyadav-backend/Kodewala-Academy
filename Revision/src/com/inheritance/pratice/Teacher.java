package com.inheritance.pratice;

public class Teacher extends Person {

	private String subject;
	private double salary;

	public Teacher(String name, int age, String subject, double salary) {
		super(name, age); // call the person constructor
		this.subject = subject;
		this.salary = salary;
	}

	//@Override
	public void displayDetails() {
		super.displaydetails(); // print name and age
		System.out.println("Subject:" + subject);
		System.out.println("Salary:" + salary);
	}

	public static void main(String[] args) {

		Teacher teacher = new Teacher("Abhi", 34, "Java", 1000000);
		teacher.displayDetails();
	}

}
