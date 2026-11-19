package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestEmployeeDeserialization {
  
	public static void main(String[] args) {
		
		Employee2  employee = new Employee2();
		
		employee.employeeId = 101;
		employee.employeeName = "Abhishek";
		employee.password = "abc123";
		
		try (FileOutputStream fos=new FileOutputStream("employee.se");
				ObjectOutputStream   oos=new ObjectOutputStream (fos)){
			
			oos.writeObject(employee);
            System.out.println("Employee Serialized Successfully");
		
			
		} catch (IOException e) {
			e.printStackTrace();
		}
}
}
