package com.kodewala.pratice;

public class Payment {
   void pay(double amount) {
	   System.out.println("Amount:"+amount);
   } 
   void pay(double amount,String paymentMethod ) {
	   System.out.println("Amount:"+amount+" "+"and paymentMethode:"+paymentMethod);
   } 
   public static void main(String[] args) {
	
	   Payment payment = new Payment();
	   
	    payment.pay(100.32);
	    payment.pay(156.66, "UPI");
}
}
