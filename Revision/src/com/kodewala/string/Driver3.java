package com.kodewala.string;

public class Driver3 {

	public static void main(String[] args) {

		String s1 = "Java";
		String s2 = "Ja" + "va";
		String s3 = "Ja";
		String s4 = s3 + "va";
		String s5 = new String("Java");
		String s6 = s5.intern();

		System.out.println(s1 == s2);
		System.out.println(s1 == s4);
		System.out.println(s1 == s5);
		System.out.println(s1 == s6);
		System.out.println(s4.equals(s5));
		System.out.println(s2 == s6);
	}
}
