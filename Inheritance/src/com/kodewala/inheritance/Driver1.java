package com.kodewala.inheritance;

class Employee {
	String name = "Abhi";
	String address = "Banglore";
	private String empcode = "Ic123";

	public void makeIn(String empId) {
		System.out.println("Making IN" + empId);
	}
}

class Manager extends Employee {  // Mnager IS-A Employee
	public void doSomething() {
		System.out.println(name); // using the parent class attributes
		System.out.println(address);
		//System.out.println(empCode);----->empCode cannot be resolved to a variable
		makeIn(address); // using the parent class method
	}
}

public class Driver1 {
	public static void main(String[] args) {
       Manager manager = new Manager();
       manager.doSomething();
	}
}
