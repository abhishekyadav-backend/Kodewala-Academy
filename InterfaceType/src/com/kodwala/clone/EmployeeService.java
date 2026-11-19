package com.kodwala.clone;

public class EmployeeService {
    
	public Employee2 cloneEmployee2(Employee2 employee2)
			throws CloneNotSupportedException {
		  
		return (Employee2)employee2.clone();
	} 
}
