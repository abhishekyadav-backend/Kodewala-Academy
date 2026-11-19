package com.kodewala.pratice;

public class CalculatorTest {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		System.out.println("Sume of two integer:"+c.calculate(12,23));
		System.out.println("Sume of three  integer:"+c.calculate(10, 90, 50));
		System.out.println("Sume of two double value:"+c.calculate(1.2, 3.5));
	}
}