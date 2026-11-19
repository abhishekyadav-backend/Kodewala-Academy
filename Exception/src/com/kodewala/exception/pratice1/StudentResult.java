package com.kodewala.exception.pratice1;

public class StudentResult {
	public static void main(String[] args) {
		System.out.println("Student Result START");

		String studentName = null;
		int[] marks = { 85, 90, 75 };

		try {
			// Risky code1
			System.out.println(studentName.length());

			// Risky code 2
			int result = 100 / 0;

			// Risky code 3
			System.out.println(marks[5]);
		} catch (NullPointerException e) {
			System.out.println("Student name is missing");

		}

		catch (ArithmeticException e) {
			System.out.println("Cannot divied by zero");

		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid arry index");
		}
		System.out.println("Result Processing END");
	}
}
