package com.inheritance.pratice;

public class SmartPhone extends Phone {

	private int ram;

	public SmartPhone(String brand, int ram) {
		super(brand);
		this.ram = ram;
	}

	public void browser() {
		System.out.println("Browsing  the internet.....");

	}

	public void takephoto() {
		System.out.println("Taking the photo......");
	}
      @Override
	public void displayDeatils() {
		super.displayDeatils();
		System.out.println("RAM:" + ram + "GB");
	}

	public static void main(String[] args) {

		SmartPhone smartPhone = new SmartPhone("Samsung", 8);

		smartPhone.displayDeatils();
		smartPhone.call();
		smartPhone.browser();
		smartPhone.takephoto();
	}
}
