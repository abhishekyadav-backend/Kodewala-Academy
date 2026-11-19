package com.kodewala.pratice3;

public class Student {
   
	String studentId;
	String studentName;
	
	Student() {
		
		studentId = "ST101";
		studentName = "Abhishek";
		
	} 
	void displayStudentDetails() {
		System.out.println("StudentID:"+studentId);
		System.out.println("Student Name:"+studentName);
	}
}
