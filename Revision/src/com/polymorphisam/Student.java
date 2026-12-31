package com.polymorphisam;

public class Student {

	String name;
	int rollNo;
	double marks;

	public Student(String name, int rollNo, double marks) {
		super();
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "name: " + name + " ,rollNo: " + rollNo + ",Marks: " + marks;
	}

	public static void main(String[] args) {

		Student s1 = new Student("Abhi", 101, 58.77);

		Student s2 = new Student("Avi", 102, 98.0);

		System.out.println(s1);
		System.out.println(s2);
	}
}
