package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestEmployee {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.empId = 101;
		e1.empName = "Abhishek Yadav";
		e1.department = "IT";
		e1.salary = 2222000.2;
		
		try {
			FileOutputStream fos=new FileOutputStream("employee.ser");
			
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			oos.writeObject(e1);
			oos.close();
			fos.close();
			
			System.out.println("Employee serialization completed successfuly");
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
