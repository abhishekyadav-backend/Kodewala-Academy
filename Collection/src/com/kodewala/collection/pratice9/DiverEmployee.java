package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class DiverEmployee {

	public static void main(String[] args) {

		TreeSet<Employee> employees = new TreeSet<Employee>();

		employees.add(new Employee(101, "Rahul", 80000, 5));
		employees.add(new Employee(102, "Amit", 60000, 3));
		employees.add(new Employee(103, "Priya", 90000, 4));
		employees.add(new Employee(104, "Neha", 80000, 7));
		employees.add(new Employee(105, "Karan", 60000, 5));
		employees.add(new Employee(106, "Ravi", 90000, 6));
		employees.add(new Employee(107, "Pooja", 80000, 7));
         
		for (Employee e:employees) {
			System.out.println(e);
		}
	}
}
