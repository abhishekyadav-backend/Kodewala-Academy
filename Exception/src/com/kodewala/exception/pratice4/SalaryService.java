package com.kodewala.exception.pratice4;

public class SalaryService {
  
	public void processSalary(Employee employee) {
		 
		if (employee.salary<= 0) {
			throw new IllegalArgumentException("Salary must be greater than zero");
		} 
		
		System.out.println("Employee Name:"+employee.employeeName);
		System.out.println("Employee Salary:"+employee.salary);
		System.out.println("Salary Processing Successful");
	}

public void mai(String []args) {
	
	Employee employee = new Employee();
	 
	employee.employeeName = "Abhi";
	employee.salary = 25000;
	
	SalaryService service = new SalaryService();
	
	try {
		service.processSalary(employee);
	}catch (IllegalArgumentException e) {
		System.out.println("Salary Processing Faild:"+e.getMessage());
	}
 }
}