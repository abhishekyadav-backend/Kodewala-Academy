package com.kodewala.interface3;

public class ShoppingDriver {
	public static void main(String[] args) {
        
		AmazonShopping a1  = new AmazonShopping();
		int amazonResult = a1.calculateDiscount(100000, 10);
		System.out.println("Amazon Final Amount:"+amazonResult);
		a1.displayOffer("10% Discount");
		
		System.out.println("------------");
		
		FlipkartShopping f1 = new FlipkartShopping();
		int flipkartResult = f1.calculateDiscount(1000000,10);
		System.out.println("10% Discount + 50 Coupon");
	}
}
