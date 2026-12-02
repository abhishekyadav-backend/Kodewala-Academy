package com.kodewala.collection.pratice5;

public class DriverPerson {

	public static void main(String[] args) {

		Person p1 = new Person(101, "Abhishek");
		Person p2 = new Person(101, "Abhishek");
		Person p3 = p1;

		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
		System.out.println(p3.hashCode());

		System.out.println(p1 == p2);
		System.out.println(p1 == p3);

	}
}
