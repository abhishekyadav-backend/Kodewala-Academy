package com.kodewala.exception.pratice1;

public class FinallyExample {
  
	public static void main(String[] args) {
		try {
			System.out.println("Try block");
			int result = 10/0;
		}
		catch(ArithmeticException e) {
			System.out.println("Exception handled");
		} 
		finally {
			System.out.println("Finally block executed");
		}
	}
}
