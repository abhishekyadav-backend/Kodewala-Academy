package com.kodewala.collection.pratice9;

import java.security.PublicKey;

public class Employee implements Comparable<Employee> {

	int employeeId;
	String employeeName;
	int salary;
	int experience;

	public Employee(int employeeId, String employeeName, int salary, int experience) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.salary = salary;
		this.experience = experience;
	}

	@Override
	public int compareTo(Employee e) {
		int result = Integer.compare(e.salary, this.salary);

		if (result == 0) {
			result = Integer.compare(e.experience, this.experience);
		}
			if (result == 0) {
				result = Integer.compare(this.employeeId, e.employeeId);
			}
			return result;
		} 
		@Override
	    public String toString() {
	        return employeeId + " - " + employeeName+ " - Salary: " + salary + " - Experience: " + experience;
	}

}
