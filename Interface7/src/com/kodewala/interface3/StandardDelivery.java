package com.kodewala.interface3;

public class StandardDelivery implements IDelivery {

	@Override
	public int calculateShipping(int weight, int rate) {
		 int ShippingCharge = weight *rate;
		return ShippingCharge;
	}

	@Override
	public void displayDeliveryMode(String name) {
		System.out.println("Standard Delivery name:"+name);
	}

}
