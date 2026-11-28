package com.kodewala.string;

public class Driver {
 
	public static void main(String[] args) {
		
		String p1 = "JAVA";
		String p2 = "JA"+"VA";
		String p3 = new String ("JAVA");
		String p4 = "JA"+p1.substring(2);
		String p5 = p4.intern();
		
		System.out.println(p1==p2);
		System.out.println(p1==p3);
		System.out.println(p1==p4);
		System.out.println(p1==p5);
		
		System.out.println(p1.equals(p2));
		System.out.println(p1.equals(p3));
		System.out.println(p1.equals(p4));
		
	     String result = p3+p4;
	     System.out.println(result);
	}
}
