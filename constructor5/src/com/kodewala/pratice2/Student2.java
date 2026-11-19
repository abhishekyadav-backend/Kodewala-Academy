package com.kodewala.pratice2;

public class Student2 {
 
	int id;
	String name;
	
	 Student2() {
		System.out.println("Default Constructor Called");
	}
	 Student2(int id){
		 this.id  = id;
		 System.out.println("Student ID:"+id);
	 }
	 Student2(int id, String name){
		 this.id = id;
		 this.name = name;
		 System.out.println("Student ID:"+id);
		 System.out.println("Student Name:"+name);
	 }
}