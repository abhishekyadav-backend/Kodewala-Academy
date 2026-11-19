package com.kodwala.clone;

public class TestEmployee {

	public static void main(String[] args) throws CloneNotSupportedException {
		 
		
		Employee emp1 = new Employee(101,"Abhishek", 333.000, "java Backend");
		  
		System.out.println();
		
		Employee emp2 = (Employee)emp1.clone(); 
		
		System.out.println("Original employee Details:");
		
		System.out.println("Employee ID:"+emp1.employeeId);
		System.out.println("Employee Name:"+emp1.employeeName);
		System.out.println("Employee Salary:"+emp1.salary);
		
		System.out.println("\nCloned Employee Details:");
		
		System.out.println("Employee ID:"+emp2.employeeId);
		System.out.println("Employee Name:"+emp2.employeeName);
		System.out.println("Employee Salary:"+emp2.salary); 
		
		emp2.salary = 60000.444;
		System.out.println("\n After Update Cloned Employee Salary:");
		
		System.out.println("Original Salary:"+emp1.salary);
		System.out.println("Cloned  Salary :"+emp2.salary);
		
		System.out.println("\n Are both object Same ?"+(emp1==emp2));
		
	}
}