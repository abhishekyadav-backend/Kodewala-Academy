package com.kodewala.pratice;

public class Overload {
	void display(int a, double b) {
		System.out.println("First method:int,double");
	}

	void display(double a, int b) {
		System.out.println("Second methode double,int");
	}

	public static void main(String[] args) {

		Overload overload = new Overload();
		overload.display(789, 5546.2);
		overload.display(10.5, 20);
	}
}
