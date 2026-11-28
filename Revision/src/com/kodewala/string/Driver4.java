package com.kodewala.string;

public class Driver4 {

	public static void main(String[] args) {

		String a = "Java";
		String b = "Backend";

		String s1 = "JavaBackend";
		String s2 = a + b; 
		String s3 = "Java"+"Backend";
		String s4 = a + "Backend";
		String s5  = "Java"+b;
		
		System.out.println(s1 == s2);
		System.out.println(s1==s3);
		System.out.println(s1==s4);
		System.out.println(s1== s5);
		System.out.println(s2.equals(s3)); 
		
	}
}
