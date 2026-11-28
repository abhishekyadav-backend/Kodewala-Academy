package com.kodewala.string;

public class Driver5 {

	public static void main(String[] args) {

		String s1 = "Java";
		String s2 = "Java";

		String s3 = new String("Java");
		String s4 = new String("Java");

		String s5 = "Ja" + "va";
		String s6 = s1 + s2; 
		
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s1.equals(s3));
		System.out.println(s1==s5);
		System.out.println(s1==s6);
		System.out.println(s1.equals(s6));
	}
}
