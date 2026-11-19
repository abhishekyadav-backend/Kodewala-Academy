package com.kodewala.pratice3;

public class Employee {

	
	String emplyeeId;
	String emplpyeeName;
	double salary;
	public Employee(String emplyeeId, String emplpyeeName, double salary) {
		super();
		this.emplyeeId = emplyeeId;
		this.emplpyeeName = emplpyeeName;
		this.salary = salary;
	}
	
	void displayEmployeeDetails() {
		
		System.out.println("Employee ID:"+emplyeeId);
		System.out.println("Employee Name:"+emplpyeeName);
		System.out.println("Salary:"+salary);
		System.out.println();
	}
}
