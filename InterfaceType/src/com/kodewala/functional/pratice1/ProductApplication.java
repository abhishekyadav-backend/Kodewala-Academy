package com.kodewala.functional.pratice1;

public class ProductApplication {

	public static void main(String[] args) {

		IDiscount d1 = (price) -> {
			double discount = price * 20 / 100;

			double finalprice = price - discount;
			
			System.out.println("Product price :" + price);
			System.out.println("Discount:" + discount);
			
			return finalprice;
		};

		double result = d1.calculateDiscount(50000);
		
		System.out.println("Final price:" + result);
	}
}