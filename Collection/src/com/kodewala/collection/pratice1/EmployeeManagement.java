package com.kodewala.collection.pratice1;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagement {

	public static void main(String[] args) {
		// Creating ArrayList
		ArrayList<String> employees = new ArrayList<String>();

		// Adding employee names
		employees.add("Abhi");
		employees.add("Rahul");
		employees.add("Aman");
		employees.add("Priya");

		// Adding null values
		employees.add(null);
		employees.add(null);

		// Adding duplicate employee
		employees.add("Rahul");

		// Printing all employees
		System.out.println("Employee List");
		System.out.println(employees);

		// Printing total employees
		System.out.println("Toatal employee:" + employees.size());

	}
}
