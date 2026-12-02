package com.kodewala.collection.pratice5;

import java.util.HashSet;
import java.util.Set;

public class DriverEmployee2 {

	public static void main(String[] args) {
		
		Set<Employee>employee = new HashSet<>();
		
		Employee e1 = new Employee(101, "Abhishek");
        Employee e2 = new Employee(102, "Amit");
        Employee e3 = new Employee(101, "Rahul");

        employee.add(e1);
        employee.add(e2);
        employee.add(e3);
        
        System.out.println("Employees: " + employee);
        System.out.println("Total employees: " + employee.size());
	}
}
