package com.kodewala.pratice2;

public class Calculator implements ICalculator {

	@Override
	public int add(int a, int b) {
		return a + b;
	}

	@Override
	public int subtract(int a, int b) {
		return a - b;
	}
 public static void main(String[] args) {
	Calculator c1 = new Calculator();
	
	 int result = c1.add(5, 10);
	 int result2 = c1.subtract(50,30);
	 
	 System.out.println("Addition:"+result);
	 System.out.println("Subtract:"+result2);
	 
}
}