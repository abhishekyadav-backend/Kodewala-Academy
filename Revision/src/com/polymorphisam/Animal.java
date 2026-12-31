package com.polymorphisam;

public class Animal {

	void sound() {
		System.out.println("Animal makes a sound");
	}

}

class Dog extends Animal {
	@Override
	void sound() {
		System.out.println("Dog says:Woof");
	}
}

class Cow extends Animal {
	@Override
	void sound() {
		System.out.println("Cow Says: Moo");
	}
}

class Cat extends Animal {
	@Override
	void sound() {
		System.out.println("Cat says:Meow");
	}
}

class SoundTest {
	static void makeSound(Animal a) {
		a.sound();
	}

	public static void main(String[] args) {

		makeSound(new Dog());
		makeSound(new Cow());
		makeSound(new Cat());

	}
}
