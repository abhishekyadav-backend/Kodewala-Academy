package com.kodewala.pratice3;

public class TestEmployee {

	public static void main(String[] args) {

		Employee e1 = new Employee("101", "Abhishek", 5000000);
		Employee e2 = new Employee("102", "Rahul", 6000000);
		Employee e3 = new Employee("103", "Amit", 4500);

		e1.displayEmployeeDetails();
		e2.displayEmployeeDetails();
		e3.displayEmployeeDetails();
	}
}
