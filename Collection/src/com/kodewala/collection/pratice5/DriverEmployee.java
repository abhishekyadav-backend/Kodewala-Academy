package com.kodewala.collection.pratice5;

import java.util.HashSet;
import java.util.Set;

public class DriverEmployee {

	    public static void main(String[] args) {

	        Set<Employee> employees = new HashSet<>();

	        employees.add(new Employee(101, "Abhishek"));
	        employees.add(new Employee(102, "Amit"));
	        employees.add(new Employee(103, "Rohit"));
	        employees.add(new Employee(101, "Rahul"));
	        employees.add(new Employee(104, "Vikash"));
	        employees.add(new Employee(102, "Amit Kumar"));

	        // Printing employees
	        for (Employee emp : employees) {
	            System.out.println(emp);
	        }

	        System.out.println("Total Unique Employees: " + employees.size());
	    }
	}

