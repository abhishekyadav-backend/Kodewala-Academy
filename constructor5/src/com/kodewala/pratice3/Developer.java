package com.kodewala.pratice3;

public class Developer extends Employee {

	String programingLanguage;

	public Developer(String emplyeeId, String emplpyeeName, double salary, String programingLanguage) {
		super(emplyeeId, emplpyeeName, salary);
		this.programingLanguage = programingLanguage;
	}

	void displayDetails() {
		System.out.println("Employee Id:" + emplyeeId);
		System.out.println("Employee Name:" + emplpyeeName);

		System.out.println("Programing Language :" + programingLanguage);
	}

}