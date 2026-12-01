package com.kodewala.collection.set;

class Person {

}

public class Driver {

	public static void main(String[] args) {

		String city1 = "Chennai";
		String city2 = "Chennai";

		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();

		System.out.println(hash1);
		System.out.println(hash2);

		Person p1 = new Person();
		Person p2 = new Person();

		System.out.println(p1.hashCode());

		System.out.println(p2.hashCode());

	}
}
