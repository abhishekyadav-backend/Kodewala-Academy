package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

public class Test {

	public static void main(String[] args) {

		// Create student object
		Student student = new Student();
		student.studentId = 101;
		student.studeName = "Abhishek";
		student.course = "Java  Backed";

		// serialization
		try {

			FileOutputStream fos = new FileOutputStream("student.ser");

			ObjectOutputStream oos = new ObjectOutputStream(fos);

			oos.writeObject(student);
			oos.close();
			fos.close();

			System.out.println("Serializaton Completed successfully");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
