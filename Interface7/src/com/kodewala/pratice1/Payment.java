package com.kodewala.pratice1;

  public interface Payment {
  void pay();
}
class UpiPayment implements Payment{
	@Override
	 public  void pay() {
		System.out.println("Payment completed using UPI");
	}
}
