package com.kodewala.interface3;

public class TestCourse {
	public static void main(String[] args) {

		JavaCourse C1 = new JavaCourse();
		int result = C1.calculateCourse(30000, 10);
		System.out.println("Discount:" + result);

		System.out.println("----------------------");

		Paython p1 = new Paython();
		int result2 = p1.calculateCourse(10000, 20);
		System.out.println("Discount Amount:" + result2);
	}
}
