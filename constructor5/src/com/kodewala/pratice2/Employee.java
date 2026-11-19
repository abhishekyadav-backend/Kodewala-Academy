package com.kodewala.pratice2;

public class Employee {
	String empId;
     String empName;
	 public Employee(String empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	 }
     void display() {
    	 System.out.println("Employee ID:"+empId);
    	 System.out.println("Employee Name:"+empName);
     }
}
