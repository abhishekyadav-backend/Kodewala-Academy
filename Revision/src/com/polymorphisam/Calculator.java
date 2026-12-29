package com.polymorphisam;

public class Calculator {

	// add two integer
	int add(int a, int b) {
		return a + b;
	}

	// Add three integer
	int add(int a, int b, int c) {
		return a + b + c;
	}

	// Add two double
	double add(double a, double b) {
		return a + b;
	}

	public static void main(String[] args) {

		Calculator cal = new Calculator();

		System.out.println("Sum of 2 ints:" + cal.add(10, 20));
		System.out.println("Sum of 3 ints:" + cal.add(10, 20, 30));
		System.out.println("Sum of 2 double:" + cal.add(5.0, 3.5));
	}
}
