package com.kodewala.ecapsulation;

public class Student3Driver {

		public static void main(String[] args) {
			
			Student3 s = new Student3(101, "Ravi", 85);
			System.out.println("Initial marks: " + s.getMarks());

			// valid update
			s.setMarks(95);
			System.out.println("After valid update: " + s.getMarks());

			// invalid update
			try {
				s.setMarks(150);
			} catch (IllegalArgumentException e) {
				System.out.println("Error: " + e.getMessage());
			}

			// marks unchanged after the failed attempt
			System.out.println("Marks still: " + s.getMarks());

			// invalid value through the constructor
			try {
				Student3 bad = new Student3(102, "Asha", -10);
			} catch (IllegalArgumentException e) {
				System.out.println("Constructor rejected: " + e.getMessage());
			}
		}
	}

