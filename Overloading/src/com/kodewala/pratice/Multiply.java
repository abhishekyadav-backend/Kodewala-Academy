package com.kodewala.pratice;

public class Multiply {
	void multiply(int a, int b) {
		System.out.println("Multiply of two int  number:" + a * b);
	}

	void multiply(double a, double b) {
		System.out.println("Multiply of duble number" + a * b);
	}

	public static void main(String[] args) {

		Multiply multiply = new Multiply();
		multiply.multiply(10, 20);
		multiply.multiply(2.5, 3.9);
	}
}
