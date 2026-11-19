package com.kodewala.oops;

public class Driver {
	public static void main(String[] args) {

		Payment payment = new Payment(1000);
		
		payment .doCreadit(200);
		payment.doDebit(800);
		
		System.out.println(payment.getBalance());
		
	}
}
