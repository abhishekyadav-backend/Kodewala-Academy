package com.kodewala.interfacetype2.pratice;

public class SalaryDocument implements IConfidential { 
	
	private String employeeName;
	private double salary;
	public SalaryDocument(String employeeName, double salary) {
		super();
		this.employeeName = employeeName;
		this.salary = salary;
	}
	public void displaySalaryDetails() {
		System.out.println("Employee Name:"+employeeName);
		System.out.println("Salary"+salary);
	}
}
