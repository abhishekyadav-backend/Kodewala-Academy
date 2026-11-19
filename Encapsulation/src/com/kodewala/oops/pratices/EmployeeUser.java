package com.kodewala.oops.pratices;

public class EmployeeUser {
	public static void main(String[] args) {
		Employee emp = new Employee();

		emp.setSalary(25000);
		System.out.println("Salary:" + emp.getsalary());
		
		emp.setSalary(-5000);
		System.out.println("Salary:"+ emp.getsalary());
	}
}
