package com.kodewala.string;

public class Driver2 {
   
	public static void main(String[] args) {
		
		String s1  = "Java";
		String s2  = "Java";
		String s3 = new String ("Java");
		String s4 = "Backend";
		
		// Using ==
		System.out.println(s1 == s2);
		System.out.println(s1 == s3);
		
		// Using equals()
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s4));
		
		// Using Concart()
		
		String result = s1+s4;
		System.out.println(result);
		
		// Find Length
		
		System.out.println(result.length());
		
	}
}
