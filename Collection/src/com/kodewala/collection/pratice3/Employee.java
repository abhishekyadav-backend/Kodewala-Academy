package com.kodewala.collection.pratice3;

import java.util.ArrayList;

public class Employee {
 
	public static void main(String[] args) {
		
		ArrayList<Integer> emp = new ArrayList<Integer>();
		
		emp.add(123);
		emp.add(423);
		emp.add(644);
		emp.add(896789);
		emp.add(987); 
		
		
		System.out.println("Find the particular empID:"+emp);
		
		int searchID = 987;
		
		if (emp.contains(searchID)) {
			System.out.println("Employee Id found:"+searchID);
		}else {
			System.out.println("Employee ID is not found:"+searchID);
		} 
		int removeID = 423;
		
		if (emp.contains(removeID)) {
			emp.remove(Integer.valueOf(removeID));
			System.out.println("Employee Id removed:"+removeID);
		}else {
			System.out.println("Employee ID  not found");
		}
		System.out.println("Toatal number of Empoyees:"+emp.size());
		System.out.println("Even Employee IDs:");
		
		for(int id:emp) {
			 if (id%2 == 0) {
				System.out.println(id);
			}
		}
	}
}
