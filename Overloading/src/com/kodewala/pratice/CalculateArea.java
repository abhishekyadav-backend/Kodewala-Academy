package com.kodewala.pratice;

public class CalculateArea {
	void showArea(int side) {
		System.out.println("Area of square = " + side * side);
	}

	void showArea(int lenth, int breath) {
		System.out.println("Area of Rectangle = " + lenth * breath);
	}

	public static void main(String[] args) {
		CalculateArea calculateArea = new CalculateArea();
		calculateArea.showArea(10);
		calculateArea.showArea(10, 20);
	}
}
