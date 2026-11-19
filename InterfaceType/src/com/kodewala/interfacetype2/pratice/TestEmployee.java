package com.kodewala.interfacetype2.pratice;

public class TestEmployee {
	public static void main(String[] args) {

		Employee emp = new Employee(101, "Abhi");
		
		if (emp instanceof ISecureData) {  
			System.out.println("Employee implements IsecureData");
			System.out.println("Employee data is approved for process");
			
		}else {
			System.out.println("Employee is not approved");
		}
		emp.displayDetails();
	}
}
