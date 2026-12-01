package com.kodewala.ecapsulation;

public class Student2Driver {

	public static void main(String[] args) {

		Student2 s = new Student2(101, "Abhi", 89);

		System.out.println("Roll No:" + s.getRollNo());
		System.out.println("Name:" + s.getName());
		System.out.println("marks:" + s.getMarks());

//		s.setName("Abhi kumar");  allowed
//		System.out.println("Update:" + s.getName());
	}
}
