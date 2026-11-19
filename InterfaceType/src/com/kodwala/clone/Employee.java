package com.kodwala.clone;

public class Employee  implements Cloneable {
    
	int employeeId;
	String employeeName;
	double salary;
	String department;
	public Employee(int employeeId, String employeeName, double salary, String department) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.salary = salary;
		this.department = department;
	}
	@Override
	public Object clone()throws CloneNotSupportedException{
		
		return super.clone();
	}
}
