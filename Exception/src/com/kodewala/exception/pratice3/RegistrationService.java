package com.kodewala.exception.pratice3;

public class RegistrationService {

	public void registerEmployee(String employeeId, String age) {

		int empID = Integer.parseInt(employeeId);
		int empage = Integer.parseInt(age);

		if (empID <= 0) {
			throw new IllegalArgumentException("Invalid employee ID");

		}
		if (empage<= 18) {
			throw new  IllegalArgumentException("Employee must be at least 18 years old");
		}
		System.out.println("Employee ID:"+empID);
		System.out.println("Employee Agee:"+empage);
		System.out.println("Employee registered successfully");

	}
}
