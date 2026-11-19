package com.kodewala.exception.pratice3;

public class EmployeeService {
   
	public void processSalary(int employeeId, int salary) {
		
		if (employeeId <= 0) {
			 throw new IllegalArgumentException("Invalid employee ID");
		}
		if (salary <= 0) {
			throw new IllegalArgumentException("Invalid salary");
		} 
		     
		System.out.println("Employee ID:"+employeeId);
		System.out.println("Salary:"+salary);
		
		if (salary > 1500) {
			 throw new IllegalArgumentException("Salary below minimum limit");
		}else {
			System.out.println("Salary processed successfully");
		}
	}
}
