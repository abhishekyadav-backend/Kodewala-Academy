package com.ecapsulation;

public class Rectangle {

	private int length;
	private int width;

	public int getlength() {
		return length;
	}

	public void setlength(int length) {

		if (length > 0) {
			this.length = length;
		} else {
			System.out.println("invalid length" + length);
		}

	}

	public int getwidth() {
		return width;
	}

	public void setwidth(int width) {

		if (width > 0) {
			this.width = width;
		} else {
			System.out.println("Invalid widht" + width);
		}

	}

	public double getArea() {
		return (length + width);
	}

	public double getPerimeter() {
		return 2 * (length + width);
	}

	public static void main(String[] args) {

		Rectangle r = new Rectangle();

		r.setlength(10);
		r.setwidth(5);
		r.setwidth(-3); // reject hoga

		System.out.println("Length:" + r.getlength());
		System.out.println("Width:" + r.getwidth());
		System.out.println("Area:" + r.getArea());
		System.out.println("perimeter:" + r.getPerimeter());
	}
}
