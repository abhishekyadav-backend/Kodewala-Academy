package com.kodewala.string;

public class Driver8 {

	public static void main(String[] args) {

		String s1 = "Code";
		String s2 = "wala";
		String s3 = "Codewala";
		String s4 = s1 + s2;
		String s5 = "Code" + "wala";
		String s6 = s4 + "";
		String s7 = s6.intern();

		System.out.println(s3 == s4);
		System.out.println(s3 == s5);
		System.out.println(s3 == s6);
		System.out.println(s3 == s7);

		System.out.println(s3.equals(s4));
		System.out.println(s3.equals(s5));
		System.out.println(s3.equals(s6));
		System.out.println(s3.equals(s7));

		System.out.println((s1 + s2) == s5);
	}
}
