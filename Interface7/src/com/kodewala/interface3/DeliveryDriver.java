package com.kodewala.interface3;

public class DeliveryDriver {
	public static void main(String[] args) {

		ExpressDelivery d1 = new ExpressDelivery();
		int expressResult = d1.calculateShipping(5, 20);
		System.out.println("Express Shipping Charge:" + expressResult);

		System.out.println("---------------------------");
		
       StandardDelivery s1 = new StandardDelivery();
       
      
		int standardResult = s1.calculateShipping(5,20);
		System.out.println("Standard Shipping Charge:"+standardResult);
	}
}
