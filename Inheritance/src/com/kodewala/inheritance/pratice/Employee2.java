package com.kodewala.inheritance.pratice;

public class Employee2 {
	
	int  employeeID;
	String name;
	double salary;
	
	public Employee2(int employeeID, String name, double salary) {
		//super();
		this.employeeID = employeeID;
		this.name = name;
		this.salary = salary;
	}
	
	void displayEmployeeDetails() {
		System.out.println("Employee ID:"+employeeID);
		System.out.println("Name:"+name);
		System.out.println("Salary:"+salary);
	}
}
