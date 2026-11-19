package com.kodewala.pratice3;

 class Order {
  
	Order(){
		this(101);
		System.out.println("Order default constructor");
	} 
	Order (int orderId){
		System.out.println("Order parameterized constructor");
	} 
	
}
 class OnlineOrder extends Order{
	 
	  OnlineOrder() {
		this("Amazon");
		System.out.println("Online default constructor");
		 
	}

	   OnlineOrder(String plateform ) {
		super();
		System.out.println("Online parameterized constructor");
	  }
 }
 