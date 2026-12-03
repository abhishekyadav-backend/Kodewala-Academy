package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class DriverEmployee2 {

	public static void main(String[] args) {

		Set<Employee> employee = new HashSet<>();

		employee.add(new Employee(101, "Abhishek"));
		employee.add(new Employee(102, "Amit"));
		employee.add(new Employee(103, "Rahul"));
		employee.add(new Employee(101, "Rohit"));

		System.out.println("Employee:" + employee);
		System.out.println("Total employee:" + employee.size());

	}
}
