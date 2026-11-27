package com.kodewala.collection.pratice1;

import java.util.Scanner;

public class EmployeeMgmt {
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter number of employee");
	int size = sc.nextInt();
	
	int []salaries = new int [size];
	int totalSalary = 0;
	System.out.println("Enter Employee salaries");
	
	for (int i = 0; i<salaries.length;i++) {
		salaries[i] = sc.nextInt();
		
		totalSalary = totalSalary+salaries[i];
	} 
	System.out.println("Employee salaries:");
	for (int i = 0;i<salaries.length;i++) {
		System.out.println("Employee"+(i+1)+"Salary:"+salaries[i]);
	} 
	System.out.println("Total salary Expense:"+totalSalary);
	sc.close();
   } 
}
