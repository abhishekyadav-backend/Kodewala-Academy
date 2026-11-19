package com.kodewala.inheritance.pratice;

public class Employee {
	String name;
	int salary;

	void displayEmployeeDetails() {
		System.out.println("Employee Name:" + name);
		System.out.println("Employee Salary:" + salary);
	}
}

class Manager extends Employee {
  String department;

void displayManagerDetails() {
	System.out.println("Department:"+ department);
 }
}
