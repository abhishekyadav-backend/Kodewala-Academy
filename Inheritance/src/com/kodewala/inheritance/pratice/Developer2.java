package com.kodewala.inheritance.pratice;

public class Developer2 extends Employee2 {

	String programmingLanguage;

	public Developer2(int employeeID,String name,double salary, String programmingLanguage) {
		super(employeeID, name, salary);
		this.programmingLanguage = programmingLanguage;
	}
	
	void displayDeveloperDetails() {
		displayEmployeeDetails();
		System.out.println("programmingLanguage:"+programmingLanguage);
	}
	
}

