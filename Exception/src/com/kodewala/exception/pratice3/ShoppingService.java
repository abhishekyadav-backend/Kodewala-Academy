package com.kodewala.exception.pratice3;

public class ShoppingService {
   
	public int calculateDiscount(int amount,int discount) {
		
		
		if (amount<=0) {
			throw new IllegalArgumentException("Invalid amount");
		}
		if (discount<= 0 || discount>=100) {
			throw new IllegalArgumentException("Invalid discount");
		} 
		int finalAmount  = amount - (amount*discount /100);
		return finalAmount;
	}
}
