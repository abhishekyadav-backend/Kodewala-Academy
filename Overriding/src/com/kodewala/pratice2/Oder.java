package com.kodewala.pratice2;

 class Order {
   void displayStatus() {
	   System.out.println("Order is placed");
   }
}
class OnlineOrder extends Order{
	void displayStatus() {
		super.displayStatus();
		System.out.println("Online order is being delivered");
		
	}
}