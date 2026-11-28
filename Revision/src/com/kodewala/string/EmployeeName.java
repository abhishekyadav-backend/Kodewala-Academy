package com.kodewala.string;

public class EmployeeName {

	public static void main(String[] args) {

		String s1 = "Abhishek";
		String s2 = "Abhishek";
		String s3 = new String("Abhishek");

		System.out.println("s1==s2" + (s1 == s2));
		System.out.println("s1==s3" + (s1 == s3));
		System.out.println("s1==s3" + (s2 == s3));

		System.out.println("s1.equal(s2):" + (s1.equals(s2)));
		System.out.println("s1.equal(s3):"+(s1.equals(s3)));
		System.out.println("s1.equal(s3):" + (s1.equals(s3)));
	}
}
