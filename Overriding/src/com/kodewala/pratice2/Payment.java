package com.kodewala.pratice2;

class Payment {
	void pay() {
		System.out.println("processing payment");
	}
}

class UPIPayment extends Payment {
	@Override
	void pay() {
		System.out.println("Payment completed using UPI");
	}
}

class CardPayment extends Payment {
	@Override
	void pay() {
		System.out.println("Payment completed using Card");
	}
}