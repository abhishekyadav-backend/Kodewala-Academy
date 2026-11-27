package com.kodewala.collection.pratice2;

import java.util.ArrayList;

public class StudentName {

	public static void main(String[] args) {
		
		ArrayList<String>name = new ArrayList<String>();
		
		name.add("Abhi");
		name.add("Sonu");
		name.add("Abhishek");
		name.add("Rohit");
		name.add("Deepak");
		
		// total students
		int total = name.size();
		
		System.out.println("Total student:"+total);
		System.out.println(name);
		
		// first student(index 0)
       System.out.println("First Student:"+name.get(0));	
       
       //Last student (index size - 1)
       System.out.println("Last Student:"+name.get(name.size()-1));
		
	}
}