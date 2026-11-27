package com.kodewala.collection.pratice3;

import java.util.ArrayList;

public class Students {
  
	public static void main(String[] args) {
		
		ArrayList<String>name = new ArrayList<String>();
		
		
		name.add("Abhishek");
		name.add("Sachine");
		name.add("Abhi");
		name.add("Rohit");
		name.add("Amit");
		
		System.out.println("Student name:"+name);
		System.out.println("Toatal numbern of student:"+name.size());
		
		if(name.contains("Abhi")) {
			System.out.println("Abhi is present ");
		}else {
			System.out.println("Abhi is note present");
		} 
		name.remove(1);
		
		System.out.println("After removing:"+name);
	}
}
