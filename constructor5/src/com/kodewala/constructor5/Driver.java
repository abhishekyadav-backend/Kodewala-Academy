package com.kodewala.constructor5;

public class Driver {
 
	public static void main(String[] args) {
		
		ElectroniceProduct electroniceProduct = new ElectroniceProduct("Iphone",1568900, "PCO1", 2);
		
		System.out.println(electroniceProduct.name);
		System.out.println(electroniceProduct.price);
		System.out.println(electroniceProduct.productId);
		System.out.println(electroniceProduct.warranty);
	}
}
