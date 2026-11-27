package com.kodewala.collection.pratice2;

import java.util.ArrayList;
import java.util.Iterator;

public class PrintListExp {
 
	public static void main(String[] args) {
		
		ArrayList<String>student = new ArrayList<String>();
		
		student.add("Rahul");
		student.add("priya");
		student.add("Amit");
		student.add("karan");
		student.add("priya");
		
		// Normal for loop
		System.out.println("-----Normal for loop------");
		for( int i = 0;i<student.size();i++) {
			System.out.println(student.get(i));
		}  
		
		// For- each loop
		System.out.println("----For-each loop--------");
		for(String name:student) {
			System.out.println(name);
		} 
		// Iterator
		System.out.println("-----Iterator-----");
		Iterator<String> it = student.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
}
