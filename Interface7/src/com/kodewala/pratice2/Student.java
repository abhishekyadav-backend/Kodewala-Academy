package com.kodewala.pratice2;

public class Student implements IStudent {

	@Override
	public void displayDetails(int Number) {
		System.out.println("Number of Student"+Number);
	}
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.displayDetails(500);
	}

}
