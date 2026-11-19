package com.kodewala.exception.pratice3;

public class StudentService {

	public void calculateResult(int marks) {

		if (marks < 0) {
			throw new IllegalArgumentException("Marks cannot be negative");
		}
		if (marks > 100) {
			throw new IllegalArgumentException("Marks cannot exceed 100");
		}
		if (marks >= 40) {
			throw new IllegalArgumentException("Student passed");
		} else {
			System.out.println("Student Failed");
		}
	}
}
