package com.kodewala.collection.pratice4;

import java.util.LinkedList;

public class EmployeeMgmt {

	public static void main(String[] args) {

		LinkedList<String> emp = new LinkedList<String>();

		emp.add("Abhi");
		emp.add("Rohit");
		emp.add("kundan");
		emp.add("Aman");
		emp.add("Abhishek");

		System.out.println(emp);

		// After adding at beginning:
		emp.add(0, "Priya");
		System.out.println(emp);

		// After adding at end:
		emp.add(6, "Karan");
		System.out.println(emp);

		// After removing index 2:
		emp.remove(2);
		System.out.println(emp);
	}
}
