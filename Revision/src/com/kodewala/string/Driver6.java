package com.kodewala.string;

public class Driver6 {

	public static void main(String[] args) {

		String s1 = "Java";
		String s2 = new String("Java");
		String s3 = "Ja" + "va";
		String a = "Ja";
		String b = "va";
		String s4 = a + b;
		String s5 = s4.intern();

		System.out.println(s1 == s2);
		System.out.println(s1 == s3);
		System.out.println(s1 == s4);
		System.out.println(s1 == s5);

		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s4));
	}
}
