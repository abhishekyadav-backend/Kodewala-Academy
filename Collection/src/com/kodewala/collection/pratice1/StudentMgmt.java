package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class StudentMgmt {

	public static void main(String[] args) {

		ArrayList<String> students = new ArrayList<String>();

		students.add("Rahul");
		students.add("Aman");
		students.add("Priya");
		students.add("Abhi");
		students.add("Rahul");
		students.add("Neha");

		System.out.println(students);

		System.out.println("Toatal student:" + students.size());
	}
}
