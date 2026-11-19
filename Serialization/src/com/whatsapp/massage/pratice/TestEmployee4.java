package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestEmployee4 {

	public static  void main(String []args) {
		 
		Employee4 emp = new Employee4();
		
		emp.empId = 101;
		emp.empName = "Abhishek";
		emp.salary = 50000;
		
		try {
			FileOutputStream fos=new FileOutputStream("employee4.ser");
			
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			oos.writeObject(emp);
			
			oos.close();
			oos.close();
			System.out.println("Employee Externalization completed successfully");
		}catch (IOException e) {
			 e.printStackTrace();
		}
	}
}
