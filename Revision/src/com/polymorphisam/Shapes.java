package com.polymorphisam;

class Shape {
	double area() {
		return 0;
	}
}

class Circle extends Shape {
	double radius;

	Circle(double radius) {
		this.radius = radius;
	}

	@Override
	double area() {
		return Math.PI * radius * radius;
	}
}

class Rectangle extends Shape {
	double length, breadth;

	Rectangle(double length, double breadth) {
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	double area() {
		return length * breadth;
	}
}

class Triangle extends Shape {
	double base, height;

	Triangle(double base, double height) {
		this.base = base;
		this.height = height;
	}

	@Override
	double area() {
		return 0.5 * base * height;
	}

	public static void main(String[] args) {
		Shape[] shapes = { new Circle(7), new Rectangle(6, 4), new Triangle(10, 5) };

		for (Shape s : shapes) {
			System.out.printf("Area of %s: %.2f%n", s.getClass().getSimpleName(), s.area());
		}
	}
}
