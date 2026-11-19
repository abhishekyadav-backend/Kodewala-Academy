package com.kodewala.inheritance.pratice;

public class EmployeeTest {
	public static void main(String[] args) {
		Manager m = new Manager();

		m.name = "Abhi";
		m.salary = 30000;
		m.department = "IT";
		
		m.displayEmployeeDetails();
		m.displayManagerDetails();
	}
}
