package com.kodewala.pratice;

public class TestDelivery {
	public static void main(String[] args) {

		Delivery d1 = new StandardDelivery();
		d1.calculateCost();
		
		
		System.out.println("------------");
		
		Delivery d2 = new ExpressDelivery();
		 d2.calculateCost();
	}
}
