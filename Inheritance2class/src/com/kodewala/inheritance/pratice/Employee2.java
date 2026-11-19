package com.kodewala.inheritance.pratice;

public class Employee2 {
	String employeeId;
	String employeename;

	public Employee2(String employeeId, String employeename) {
		super();
		this.employeename = employeename;
		this.employeeId = employeeId;
	}

	void displayEmployee2Detail() {
		System.out.println("Employee ID:" + employeeId);
		System.out.println("Employee Name:" + employeename);
	}
}

class Developer extends Employee2 {
	String programmingLanguage;

	public Developer(String employeeId, String employeename, String programmingLanguage) {
		super(employeeId, employeename);
		this.programmingLanguage = programmingLanguage;
	}
     void displayDeveloperDetail() {
    	System.out.println("ProgrammingLanguage:"+programmingLanguage);
     }
}