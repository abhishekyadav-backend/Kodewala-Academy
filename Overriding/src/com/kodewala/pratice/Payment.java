package com.kodewala.pratice;

 class Payment {
 void pay() {
	System.out.println("Payment processing");
 }
}
class UPIPayment extends Payment{ 
	@Override
	void pay() {
		System.out.println("Payment completed using UPI");
	}
}