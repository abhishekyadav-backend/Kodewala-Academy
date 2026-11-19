package com.kodewala.interface3;

public class SalaryDriver {
	public static void main(String[] args) {
     
		PermanentEmployee e1 = new PermanentEmployee();
		
		int permanentSalary = e1.calculateSalary(30000, 500000);
		System.out.println("Perment Employee Salary:"+permanentSalary);
		e1.displayDepartment("IT");
		
		System.out.println("-----------");
		
		ContractEmployee e2 = new ContractEmployee();
		int  contractSalary = e2.calculateSalary(25000,5000);
		System.out.println("Contract Employee Salary:"+ contractSalary);
		
	     e2.displayDepartment("It");
	}
}
