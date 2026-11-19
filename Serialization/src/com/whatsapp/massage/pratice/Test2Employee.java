package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Test2Employee {

	public static void main(String[] args) throws IOException {

		Employee2 employee2 = new Employee2();

		FileOutputStream fos = new FileOutputStream("employee2.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(employee2);

		oos.close();
		fos.close();
		System.out.println("Employee serialization complted successfully");
	}
}
