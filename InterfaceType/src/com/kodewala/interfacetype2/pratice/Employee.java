package com.kodewala.interfacetype2.pratice;

public class Employee implements ISecureData {
   
	private int id;
	private String  name;
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	public void displayDetails() {
		System.out.println("Employee ID:"+id);
		System.out.println("Employee Name:"+name);
	}
}
