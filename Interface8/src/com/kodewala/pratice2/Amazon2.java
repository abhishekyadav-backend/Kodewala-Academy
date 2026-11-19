package com.kodewala.pratice2;

public class Amazon2 implements IShopping2 {

	@Override
	public void placeOder(int amount) {
		System.out.println("Your amount"+amount);
		
	}
	@Override
	public void deliveryPolicy() {
		System.out.println("Amazon Prime delivery take 1 day");
	}

}
