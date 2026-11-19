package com.kodewala.pratice2;

public class Employee2 {

	
	int empId;
	String empname;

	Employee2() {
		this(101,"Abhishek");
		System.out.println("Default constructor called");
	}
     
	Employee2(int id, String name){
		 this.empId = id;
		 this.empname = name;
		 
		 System.out.println("Employee Id:"+empId);
		 System.out.println("Employee Name:"+empname);
		 
	}
}
