package com.kodewala.collection.pratice5;

public class Driver {

	public static void main(String[] args) {

		String s1 = "HDFC";
		String s2 = "SBI";
		String s3 = "HDFC";

		int hash1 = s1.hashCode();
		int hash2 = s2.hashCode();
		int hash3 = s3.hashCode();

		System.out.println(hash1);
		System.out.println(hash2);
		System.out.println(hash3);

		System.out.println(s1 == s3);

		System.out.println(s1.equals(s3));
	}
}
