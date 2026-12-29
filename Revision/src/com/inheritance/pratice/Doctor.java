package com.inheritance.pratice;

public class Doctor extends Staff {
 
	private double medicalAllowance;

	public Doctor(String name, double basicSalary, double medicalAllowance) {
		super(name, basicSalary);
		this.medicalAllowance = medicalAllowance;
	}
	@Override 
	public double calculateSalary() {
		return super.calculateSalary() + medicalAllowance;
	}
}
