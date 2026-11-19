package com.kodewala.pratice.hierarchical;

public class TestPerson {
	public static void main(String[] args) {

		Student student = new Student("Abhishek", 101);
		Teacher teacher = new Teacher("Rahul", "Java");

		System.out.println("---Student Detail---- ");
		student.displayStudent();

		System.out.println("---Teacher Detail ---");
		teacher.displayTeacher();
	}
}
