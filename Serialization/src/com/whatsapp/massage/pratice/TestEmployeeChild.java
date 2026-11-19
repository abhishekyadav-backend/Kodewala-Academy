package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestEmployeeChild {
  
	public static void main(String[] args) {
		
		ChildEmployee  employee = new ChildEmployee();
		
		employee.personName = "Abhishek";
		employee.age = 39;
		
		employee.empId = 101;
		employee.salary = 500000;
		
		try {
			FileOutputStream fos=new FileOutputStream("employee.ser");
			
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			
			oos.writeObject(employee);
			
			oos.close();
			fos.close();
			System.out.println("Employee inheritance serialization completed successfully");
			
		}catch (IOException e) {
		   
			e.printStackTrace();
		}
	}
}
