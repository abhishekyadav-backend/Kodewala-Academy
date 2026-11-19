package com.whatsapp.massage.pratice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javax.imageio.spi.IIOServiceProvider;
import javax.swing.colorchooser.AbstractColorChooserPanel;

public class TestEmployee {

	public static void main(String[] args) {
		
		 Employee employee  = new Employee();
		 
		     employee.employeeId = 101;
		 	 employee.employeeName="Abhishek";
		 	 employee.salary = 5000000.0000;
		 	 
			try(FileOutputStream fos=new FileOutputStream("employee.ser");
					ObjectOutputStream  oos= new ObjectOutputStream(fos)){
				oos.writeObject(employee);
				System.out.println("Employee Serialized Successfully");
				
				
			}catch (IOException e) {
				e.printStackTrace();
			}
}

}
