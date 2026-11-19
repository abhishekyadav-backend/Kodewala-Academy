package com.kodewala.pratice;

public class Student {
	void showDetail(String name) {
		System.out.println("Show name:" + name);
	}

	void showdetail(String name, int age) {
		System.out.println("Show Name:" + name+ "  " + "Age:" + age);
	}

	public static void main(String[] args) {

		Student student = new Student();
		student.showDetail("Abhishek");
		student.showdetail("Abhi", 25);
	}
}
