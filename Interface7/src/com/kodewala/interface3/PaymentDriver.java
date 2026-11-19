package com.kodewala.interface3;

public class PaymentDriver {
	public static void main(String[] args) {

		UPIPayment u1 = new UPIPayment();
		int upiResult = u1.makePayment(1000, 10);
		System.out.println("UPI Final Amount:" + upiResult);
		
		 u1.paymentStatus("Successful");
		 
		 
		 System.out.println("-----------");
		 CardPayment cardPayment = new CardPayment();
		 int cardResult = cardPayment.makePayment(10000,10);
		 System.out.println("Card Final Amount:"+cardResult);
		 
		 cardPayment.paymentStatus("Successful");
	}
}
