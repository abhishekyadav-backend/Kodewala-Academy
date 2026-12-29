package com.abstraction.praticce;

public abstract class Shape {

	public abstract double area();

	public double paintCost() {
		return area() * 20;
	}
}
