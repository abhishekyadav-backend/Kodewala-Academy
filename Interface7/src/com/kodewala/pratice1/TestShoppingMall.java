package com.kodewala.pratice1;

public class TestShoppingMall {
	public static void main(String[] args) {
        
		ShoppingMall s1 = new ShoppingMall();
		int result = s1.calculateDiscount(1500, 20);
		System.out.println("Final Shopping Amount:"+result);
	}
}
