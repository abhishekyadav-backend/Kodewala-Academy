package com.kodewala.pratice;

class Payment {
	void pay() {
		System.out.println("Making a general payment");
	}
}
class UPIPayment extends Payment {
	@Override
	void pay() {
		System.out.println("Payment done using UPI");
	}
}
class CardPayment extends Payment{
	@Override
	void pay() {
		System.out.println("Payment using Debit/Credit Card");
	}
} 
