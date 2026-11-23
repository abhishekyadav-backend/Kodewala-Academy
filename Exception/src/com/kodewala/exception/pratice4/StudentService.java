package com.kodewala.exception.pratice4;

public class StudentService {

	public void calculateResult(Student student ) {
		 
		try { 
			int totalMarks = 0;
			
			for (int mark :student.marks) {
				
		if (mark <0 || mark > 100) { 
			throw new IllegalArgumentException("Marks must between 0 and 100");
		} 
		totalMarks = totalMarks + mark;
		}	 
			double percantage = totalMarks / 5.0;
			
			System.out.println("Student Name:"+student.studentName);
			System.out.println("Total Marks:"+totalMarks);
			System.out.println("Percantage:"+ percantage+"%");
		}catch (IllegalArgumentException e) {
			System.out.println("Calculation Faild:"+e.getMessage());
		}
	} 
	public static void main(String[] args) {
		Student student = new Student();
		student.studentName = "Abhisek";
		
		student.marks = new int [] {80,90,70,75,85};
		
		
		StudentService service  = new StudentService();
		service.calculateResult(student);
	}
}
