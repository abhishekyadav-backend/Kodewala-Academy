package com.kodewala.pratice;

public class Overloading2 {
	void calculate(int a, double b) {
		System.out.println("First methode called");
	}

	void calculate(double a, int b) {
		System.out.println("Second methode called");
	}

	public static void main(String[] args) {

		Overloading2 obj = new Overloading2();

		// this call is ambiguous
		// obj.calculate(10,10);
		// obj.calculate(10,10)
		/**
		 * The call calculate(10, 10) causes a compile-time error because both
		 * overloaded methods are equally suitable. Java cannot decide which method to
		 * call.
		 * 
		 */
		 obj.calculate(10, 10.56);
		 obj.calculate(10.98,52);
	}
}
