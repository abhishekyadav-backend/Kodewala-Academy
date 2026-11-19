package com.whatsapp.massage.pratice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestDeserialization {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

		try (FileInputStream fis = new FileInputStream("student.ser");

				ObjectInputStream ois = new ObjectInputStream(fis)) {

			Student student = (Student) ois.readObject();

			System.out.println("Student ID:" + student.studentID);
			System.out.println("Student Name:" + student.studentName);
			System.out.println("Course:" + student.course);
		} catch (IOException | ClassCastException e) {
			e.printStackTrace();
		}

	}
}
