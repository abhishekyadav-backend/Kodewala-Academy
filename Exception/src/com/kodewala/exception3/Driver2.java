package com.kodewala.exception3;

public class Driver2 {
  
	public static void main(String[] args) {
		
		String name = null;
		System.out.println(name.length()); // NullpointerException
		
		String className = "com.kodewala.exception.Driver2";
		
		try {
			Class.forName(className);
			System.out.println("class loaded");
			
		} catch (ClassNotFoundException e) {
		    e.printStackTrace();
		}
	}
}
