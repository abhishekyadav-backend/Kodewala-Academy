package com.kodewala.exception.pratice3;

public class EmployeeDriver {
     public static void main(String[] args) {
		
	EmployeeService service = new EmployeeService();
	    
	    int employeeId = 101;
	    int salary = 2500;
	       
	    try {
			   service.processSalary(employeeId, salary);
		} catch (IllegalArgumentException e) {
			 
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Payroll processing complted");
		}
  }
}