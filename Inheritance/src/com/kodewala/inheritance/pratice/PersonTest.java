package com.kodewala.inheritance.pratice;

public class PersonTest {
	public static void main(String[] args) {
          Student student = new Student();
          
          student.name ="Abhi";
          student.age = 56;
          student.rollNumber = 101;
          student.course = "BCA";
          
          student.displayPersonDetails();
          student.displayStudentDetails();
          
	}
}
