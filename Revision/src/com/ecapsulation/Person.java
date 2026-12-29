package com.ecapsulation;

public class Person {
	private String name;
	private int age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age >= 0 && age <= 120) {
			this.age = age;
		}

	}

	public static void main(String[] args) {

		Person person = new Person();

		person.setName("Abhi");
		person.setAge(25);
		person.setAge(150);// reject
		person.setAge(-5); // reject

		System.out.println("Name:" + person.getName());
		System.out.println("Age:" + person.getAge());
	}
}
