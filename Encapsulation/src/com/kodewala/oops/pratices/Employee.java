package com.kodewala.oops.pratices;

public class Employee {
    
	private  double salary;
	public void setSalary(double salary) {
		 if (salary>0) {
			this.salary = salary;
			System.out.println("salary updated successfully");
		}else {
			System.out.println("Invalid salary");
		}
	}
	public double  getsalary() {
		return salary;
	}
}
