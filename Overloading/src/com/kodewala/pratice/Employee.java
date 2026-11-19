package com.kodewala.pratice;

public class Employee {
	void displayDetails(int employeeId) {
    System.out.println("Employee Id:"+employeeId);
	} 
	void displayDetails(int employeeId,String name) {
		System.out.println("Employee Id:"+employeeId+"  " +"and Name:"+name);
	} 
	public static void main(String[] args) {
		
	   Employee employee = new Employee();
	   
	   employee.displayDetails(5445);
	   employee.displayDetails(101,"Abhi");
	}
}
