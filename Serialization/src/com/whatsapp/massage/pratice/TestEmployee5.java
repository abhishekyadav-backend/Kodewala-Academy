package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class TestEmployee5 {
    
	public static void main(String[] args) {
		
		ArrayList<Employee5>employee5List = new ArrayList<>();
		 // Employee1
		Employee5 emp1 = new Employee5();
		emp1.empId = 101;
		emp1.empName = "Abhishek";
		emp1.salary  =50000;
		
		 // Employee 2
		Employee5  emp2  = new Employee5();
		emp2.empId = 102;
		emp2.empName = "Abhi";
		emp2.salary = 60000;
		
		// Employe3
		Employee5 emp3 = new Employee5();
		emp3.empId = 103;
		emp3.empName = "Amit";
		emp3.salary = 70000;
		
		// Employee 4
		Employee5 emp4  = new Employee5();
		emp4.empId  = 104;
		emp4.empName = "Rohit";
		emp4.salary = 498898989;
		
		// Eployee 5 
		Employee5  emp5   = new Employee5();
		emp5.empId  = 105;
		emp5.empName = "Vikash";
		emp5.salary = 898895898;
		
		
		employee5List.add(emp1);
		System.out.println("Employee 1 added successfully");
		
		employee5List.add(emp2);
		System.out.println("Employee 2 added sucessfully");
		
		employee5List.add(emp3);
		System.out.println("Employee 3 added sucessfully");
		
		employee5List.add(emp4);
		System.out.println("Employee 4 added successfuly");
		
		employee5List.add(emp5);
		System.out.println("Employee 5 added successfuly");
		
		try {
			FileOutputStream  fos=new  FileOutputStream("employee.ser");
			
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			
			oos.writeObject(employee5List);
			
			oos.close();
			fos.close();
			
			System.out.println("\n All employee Externalized successfully");
		}catch (IOException e) {
			e.printStackTrace();
		}
		
	}
}
