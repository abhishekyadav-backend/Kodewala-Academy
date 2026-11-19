package com.kodewala.pratice;

public class TestDiscount {
public static void main(String[] args) {
	Discount d1 = new RegularCustomer();
	d1.getDiscount();
	System.out.println("-----------------------");
	Discount d2 = new PremiumCustomer();
	d2.getDiscount();
}
}
