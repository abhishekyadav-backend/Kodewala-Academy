package com.kodewala.pratice;

public class EmployeeSalary {

	public static void main(String[] args) {

		Employee emp1 = new Employee();
		emp1.calculateSalary();

		System.out.println("-------");

		Employee emp2 = new Manager();
		emp2.calculateSalary();
	}
}
