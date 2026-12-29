package com.ecapsulation;

public class Student {

	private String name;
	private int rollNo;
	private double markes;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {

	}

	public double getMarkes() {
		return markes;
	}

	public void setMarkes(double markes) {

	}

	public static void main(String[] args) {

		Student s = new Student();

		s.setName("Rahul");
		s.setRollNo(101);
		s.setMarkes(85.4);

		System.out.println("Name:" + s.getName());
		System.out.println("Roll No:" + s.getRollNo());
		System.out.println("Markes:" + s.getMarkes());
	}
}
