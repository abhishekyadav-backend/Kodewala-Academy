package com.polymorphisam;

import com.inheritance.pratice.Staff;

public class Employee {

	double baseSalary = 30000;

	double calculateSalary() {
		return baseSalary;
	}
}

class Manager extends Employee {
	@Override
	double calculateSalary() {
		return super.calculateSalary() + 1000;
	}
}

class Developer extends Employee {
	@Override
	double calculateSalary() {
		return super.calculateSalary() + 500;
	}

	public static void main(String[] args) {

		Employee[] staff = { new Employee(), new Manager(), new Developer() };

		for (Employee e : staff) {

			System.out.println(e.getClass().getSimpleName() + "salary:" + e.calculateSalary());
		}
	}
}