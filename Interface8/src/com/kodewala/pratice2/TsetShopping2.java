package com.kodewala.pratice2;

public class TsetShopping2 {
	public static void main(String[] args) {
		Amazon2 a1 = new Amazon2();
		a1.placeOder(10000);
		a1.deliveryPolicy();
		IShopping2.shoppingRules();
		
		System.out.println("-----------------------");
		Flipkart f1 = new Flipkart();
		f1.placeOder(8000);
		f1.deliveryPolicy();
		IShopping2.shoppingRules();
	} 
	
}
