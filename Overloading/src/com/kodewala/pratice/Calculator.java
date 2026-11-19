package com.kodewala.pratice;

public class Calculator {
	void add(int a, int b) {
		System.out.println("sume of two:" + (a + b));
	}
	void add(int a, int b, int c) {
		System.out.println("Sume of three number:"+(a+b+c));
	} 
	public static void main(String[] args) {
		Calculator calculator = new Calculator();
		
		calculator.add(10, 20);
		calculator.add(10,20, 30);
	}
}
