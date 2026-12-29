package com.abstraction.praticce;

public class Rectangle extends Shape {

	private double length;
	private double width;

	public Rectangle(double length, double width) {
		super();
		this.length = length;
		this.width = width;
	}

	@Override
	public double area() {

		return length * width;
	}

	public static void main(String[] args) {

		Shape[] shapes = { new Circle(5), new Rectangle(10, 4) };

		for (Shape s : shapes) {

			System.out.println(s.getClass().getSimpleName() + "Area:" + s.area());
			System.out.println("Paint cost :" + s.paintCost());
		}
	}
}
