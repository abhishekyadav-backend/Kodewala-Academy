package com.kodewala.classworke;

public class Driver {
	public static void main(String[] args) {
		DeliveryProcessor deliveryProcessor = new DeliveryProcessor();
       deliveryProcessor.processDelivery(new ShipRocket());
	}
}
