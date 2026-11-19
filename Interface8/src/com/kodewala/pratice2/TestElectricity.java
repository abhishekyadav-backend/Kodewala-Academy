package com.kodewala.pratice2;

public class TestElectricity {
	public static void main(String[] args) {
       
		BESCOM m1 = new BESCOM();
		m1.calculateBill(900);
		m1.customerNotification();
		IElectricity.electricityRule();
		
	}
}
