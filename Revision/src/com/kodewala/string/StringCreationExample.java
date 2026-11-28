package com.kodewala.string;

public class StringCreationExample {
	public static void main(String[] args) {

		// using literal
		String s1 = "Kodewala";
		String s2 = "Kodewala";

		// using the new Keyword
		String s3 = new String("kodewala");
		String s4 = new String("Kodewala");

		// Comparing memory
		System.out.println("s1==s2:" +(s1 == s2));
		System.out.println("s3==s4:" +(s3 == s4));
		System.out.println("s1==s3:"+(s1 == s3));
         
		// Comparing content.Meaningfully equal or not.
		System.out.println("s1.equals(s2):"+s1.equals(s2));
		System.out.println("s3.equals(s4):"+s3.equals(s4));
		System.out.println("s1.equals(s3):"+s1.equals(s3));
	}
}
