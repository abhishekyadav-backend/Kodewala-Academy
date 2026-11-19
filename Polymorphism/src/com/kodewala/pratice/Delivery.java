package com.kodewala.pratice;

 class Delivery {
	void calculateCost() {
		System.out.println("Calculating delivery cost");
	}
}

class StandardDelivery extends Delivery{
    void calculateCost() {
    	System.out.println("Standard Delivery:Rs.50");
    }
}
class ExpressDelivery extends Delivery{
	void calculateCost() {
		System.out.println("ExpressDelivery: Rs.100");
	}
}
