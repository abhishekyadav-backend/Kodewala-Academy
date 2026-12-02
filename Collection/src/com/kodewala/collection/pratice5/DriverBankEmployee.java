package com.kodewala.collection.pratice5;

import java.util.HashSet;
import java.util.Set;



public class DriverBankEmployee {

	public static void main(String[] args) {

		Set<BankEmployee> employees = new HashSet<>();

		// Adding employees
		employees.add(new BankEmployee(101, "Abhishek"));
		employees.add(new BankEmployee(102, "Amit"));
		employees.add(new BankEmployee(103, "Rohit"));
		employees.add(new BankEmployee(101, "Abhishek"));
		employees.add(new BankEmployee(104, "Rahul"));
		employees.add(new BankEmployee(102, "Amit"));

		// Printing employees
		for (BankEmployee emp : employees) {
			System.out.println(emp);
		}

		// Total unique employees
		System.out.println("Total Unique Employees: " + employees.size());
	}
}
