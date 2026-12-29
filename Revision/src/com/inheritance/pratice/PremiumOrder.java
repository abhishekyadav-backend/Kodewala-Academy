package com.inheritance.pratice;

public class PremiumOrder extends Order {

	public PremiumOrder(double foodprice) {
		super(foodprice);

	}

	@Override
	public double deliveryCharge() {
		return 0;
	}

	public static void main(String[] args) {

		Order o1 = new Order(300); 
		Order o2 = new PremiumOrder(300);
		
		o1.printBill();
		System.out.println("------");
		o2.printBill();
	}
}
