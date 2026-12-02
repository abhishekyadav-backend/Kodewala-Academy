package com.kodewala.collection.pratice5;

public class DiverPerson2 {

	public static void main(String[] args) {

		Person p1 = new Person(101, "Abhishek");
		Person p2 = new Person(101, "Abhishek");
		Person p3 = new Person(102, "Amit");

		System.out.println("p1 Hashcode:" + p1.hashCode());
		System.out.println("p2 HashCode:" + p2.hashCode());
		System.out.println("p3 HashCode:" + p3.hashCode());

		System.out.println("p1 == p2 :" + (p1 == p2));
		System.out.println("p1 == p2:" + p1.equals(p2));

		System.out.println("p1 HashCode == p2 HashCode:" + (p1.hashCode() == p2.hashCode()));

	}
}
