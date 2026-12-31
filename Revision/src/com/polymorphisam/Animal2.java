package com.polymorphisam;

public class Animal2 {

	void sound() {
		System.out.println("Animal malke a sound");
	}

	public static void main(String[] args) {

		Animal2[] animals = { new Dog2(), new Cat2() };

		for (Animal2 a : animals) {

			a.sound();

			if (a instanceof Dog2) {
				Dog2 d = (Dog2) a;
				d.fetch();
			} else if (a instanceof Cat2) {

				Cat2 c = (Cat2) a;
				c.scratch();
			}

		}
	}
}

class Dog2 extends Animal2 {
	@Override
	void sound() {
		System.out.println("Dog says: Woof");
	}

	void fetch() {
		System.out.println("Doge is fetching the ball");
	}
}

class Cat2 extends Animal2 {
	@Override
	void sound() {
		System.out.println("Cat says:Meow");
	}

	void scratch() {
		System.out.println("Cat is scratch ");
	}
}
