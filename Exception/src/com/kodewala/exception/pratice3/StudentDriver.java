package com.kodewala.exception.pratice3;

public class StudentDriver {

	public static void main(String[] args) {

		StudentService service = new StudentService();

		int marks = -10;

		try {
			service.calculateResult(marks);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Result processing complted");
		}

	}
}