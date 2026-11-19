package com.kodewala.pratice2;

public class Flipkart implements IShopping2 {

	@Override
	public void placeOder(int amount) {
		System.out.println("your amount:"+ amount);
		
	}
	@Override
	public void deliveryPolicy() {
		System.out.println("Flipkart delivery take 3 day");
	}

}
