package com.kodewala.functional.pratice1;

public class Employee {
  
	public static void main(String[] args) {
		
		ISalaryCalculator  salaryCalculator = (basicSalary)->{
			return basicSalary+(basicSalary*20/100);
		};
		double basiceSalary = 30000;
		double finalSalary  = salaryCalculator.calculateSalary(basiceSalary);
		System.out.println("Basice Salary:"+basiceSalary);
		System.out.println("Final Salary:"+finalSalary);
	}
}
