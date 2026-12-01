package com.kodewala.ecapsulation;

public class StudentDrive {

	public static void main(String[] args) {

		Student student = new Student();
		student.setName("Abhi");
		student.setRollNo(101);
		student.setMarks(90);

		System.out.println("Name:" + student.getName());
		System.out.println("Roll No:" + student.getRollNo());
		System.out.println("Marks :" + student.getMarks());
	}
}
