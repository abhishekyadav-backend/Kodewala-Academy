package com.kodewala.string2;

public class Driver {

	public static void main(String[] args) {
		String s1 = "Kodewala"; // scp ---->123qhf

		String s2 = new String("Academy"); // one object in scp + one in heap --->4321vcx

		 System.out.println(s1 == s2 );// 123qhf == 4321vcx ---> false

		//String s3 = new String("Kodewala");
		//String s4 = new String("Kodewala");

		//System.out.println(s4 == s3);
		//System.out.println(s4.equals(s3));

	}

}
