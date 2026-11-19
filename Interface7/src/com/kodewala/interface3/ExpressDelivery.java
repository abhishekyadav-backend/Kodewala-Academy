package com.kodewala.interface3;

public class ExpressDelivery implements IDelivery {

	@Override
	public int calculateShipping(int weight, int rate) {
		 int  shippingCharge = weight *rate;
		 int finalCharge = shippingCharge  + shippingCharge;
		return finalCharge;
	}

	@Override
	public void displayDeliveryMode(String name) {
       System.out.println("Express Delivery Mode:"+ name);
	}

}