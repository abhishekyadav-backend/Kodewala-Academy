package com.kodewala.pratice;

public class SalarySystem {
 void calculateSalary(double basicSalary) {
   System.out.println("Basic Salary:RS."+basicSalary);	 
 } 
 void calculateSalary(double basicSalary,double bonus) {
	 double totalSalary = basicSalary+bonus;
	 System.out.println("Basic Salary:Rs."+basicSalary+" and Bonus:"+bonus);
	 System.out.println("Total Salary:Rs."+totalSalary);
	 
 }
 public static void main(String[] args) {
	 SalarySystem salarySystem  =new SalarySystem();
	 
	 salarySystem.calculateSalary(3000000.256);
	 System.out.println("-----------------------------");
	 salarySystem.calculateSalary(30000.25, 54565);
}
}
