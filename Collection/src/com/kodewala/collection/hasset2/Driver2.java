package com.kodewala.collection.hasset2;

import java.util.HashSet;
import java.util.Set;

public class Driver2 {

	public static void main(String[] args) {

		Employee e1 = new Employee("Abhi");
		Employee e2 = new Employee("Abhi");

		Set<Employee> set = new HashSet<Employee>();
	}
}

class Employee {
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
}