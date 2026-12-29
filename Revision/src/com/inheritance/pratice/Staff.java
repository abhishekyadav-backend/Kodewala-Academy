package com.inheritance.pratice;

public class Staff {

	private String name;
	private double basicSalary;

	public Staff(String name, double basicSalary) {
		super();
		this.name = name;
		this.basicSalary = basicSalary;
	}

	public String getName() {
		return name;
	}

	public double calculateSalary() {
		return basicSalary;
	}
}
