package com.kodewala.exception.pratice3;

public class RegistrationDriver {
 
	public static void main(String[] args) {
		
		String employeeId = "101";
		String age = "25";
		
		RegistrationService s1 = new RegistrationService();
		
		try {
			s1.registerEmployee(employeeId, age);
		}catch (IllegalArgumentException e ) {
			System.out.println(e.getMessage());
		} 
		finally {
			System.out.println("Registration process Completed");
		}
 }
}