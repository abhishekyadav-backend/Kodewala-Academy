package com.kodewala.string;

public class Driver7 {
	public static void main(String[] args) {

		String id1 = "ORDER123";
		String id2 = "ORDER" + 123;
		String id3 = new String("ORDER123");
		String prefix = "ORDER";
		String number = "123";
		String id4 = prefix + number;
		String id5 = id4.intern();

		System.out.println(id1 == id2);
		System.out.println(id1 == id3);
		System.out.println(id1 == id4);
		System.out.println(id1 == id5);

		System.out.println(id1.equals(id2));
		System.out.println(id1.equals(id3));
		System.out.println(id1.equals(id4));
		System.out.println(id1.equals(id5));

		String result = id3 + id4;

		System.out.println(result == "ORDER123ORDER123");
		System.out.println(result.equals("ORDER123ORDER123"));
	}
}