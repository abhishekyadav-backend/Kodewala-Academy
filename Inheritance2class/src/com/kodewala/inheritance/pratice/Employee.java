package com.kodewala.inheritance.pratice;

public class Employee {
	String employeeName;

	public Employee(String employeeName) {
		super();
		this.employeeName = employeeName;
	}

	 void displayEmployeeDetail() {
		System.out.println("EmployeeNmae: " + employeeName);
	}
}

class Manager extends Employee {
	String department;

	public Manager(String employeeName, String department) {
		super(employeeName);
		this.department = department;
	}
	void displayManagerDetail() {
		System.out.println("Department: "+department);
	}
}