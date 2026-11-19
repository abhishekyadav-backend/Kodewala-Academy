package com.kodewala.pratice4;

public class OrderTest {
	public static void main(String[] args) {
       System.out.println("Online Order placed");
		OnlineOrder o1 = new OnlineOrder();
		o1.placeOrder(223,"Iphone" );
		o1.cancleOrder(223);
		o1.trackOrder(223);
		
		System.out.println();
		
		System.out.println("Offline Order placeed");
		OfflineOrder o2 = new OfflineOrder();
		o2.placeOrder(265,"laptop");
		o2.cancleOrder(265);
		o2.trackOrder(265);
	}
}
