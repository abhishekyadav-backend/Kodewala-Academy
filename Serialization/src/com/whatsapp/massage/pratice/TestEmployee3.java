package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestEmployee3 {

	public static void main(String[] args) {
		
		Employee3 emp1 = new Employee3();
		emp1.empId = 101;
		emp1.empName = "Abhishek";
		emp1.salary = 500055;
		
		System.out.println();
		
		Employee3 emp2 = new Employee3();
		emp2.empId = 102;
		emp2.empName = "Rahul";
		emp2.salary   = 600000;
		
		System.out.println();
		Employee3 employee3 = new Employee3();
		employee3.empId  = 103;
		employee3.empName = "Amit";
		employee3.salary = 544500000;
		try {
			FileOutputStream fos=new FileOutputStream("employee.ser");
			
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			oos.writeObject(emp1);
			System.out.println("Employee 1 serialization successfully");
			
			oos.writeObject(emp2);
			System.out.println("Employee 2 serialization successfully");
			
			oos.writeObject(employee3);
			System.out.println("Employee 3 serialization successfully");
			
			oos.close();
			fos.close();
			System.out.println("All employee serialization successfully");
			
		} catch(IOException e) {
			e.printStackTrace();
} 
	}
}
