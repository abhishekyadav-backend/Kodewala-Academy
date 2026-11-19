package com.kodewala.pratice.hierarchical;

public class Employee1 {

	String name;
	String employeeId;

	public Employee1(String name, String employeeId) {
		super();
		this.name = name;
		this.employeeId = employeeId;
	}
   public void displayEmployee() {
	   System.out.println("Name:"+name);
	   System.out.println("EmployeeID:"+employeeId);
   }
}
