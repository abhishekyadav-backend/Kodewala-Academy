package com.kodewala.pratice;

class Discount {
 void getDiscount() {
	System.out.println("General customer discount"); 
 }
}
class RegularCustomer extends Discount{
	@Override
	void getDiscount() {
		System.out.println("Regular Customer Discount : 5%");
	}
} 
class PremiumCustomer extends Discount{
  void getDiscount() {
	  System.out.println("Premium Customer Discount: 20%");
  }
}
