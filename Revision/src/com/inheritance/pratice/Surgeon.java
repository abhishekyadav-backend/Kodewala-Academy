package com.inheritance.pratice;

import java.util.concurrent.ForkJoinPool;

public class Surgeon extends Doctor {

	private double surgeryAllowance;

	public Surgeon(String name, double basicSalary, double medicalAllowance, double surgeryAllowance) {
		super(name, basicSalary, medicalAllowance);
		this.surgeryAllowance = surgeryAllowance;
	}

	@Override
	public double calculateSalary() {
		return super.calculateSalary() + surgeryAllowance;
	}

	public static void main(String[] args) {

		Staff[] staffList = { new Staff("Ramesh", 30000), new Doctor("Neha", 30000, 20000),
				new Surgeon("Arjun", 30000, 20000, 25000) };

		for (Staff s : staffList) {
          
			System.out.println(s.getName() + ":"+ s.calculateSalary());
		}
	}

}
