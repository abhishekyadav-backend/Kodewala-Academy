package com.inheritance.pratice;

public class Order {

	private double foodprice;

	public Order(double foodprice) {
		super();
		this.foodprice = foodprice;
	}

	public double getFoodprice() {
		return foodprice;
	} 
	public double deliveryCharge() {
		return 40;
	} 
	public void printBill() {
		System.out.println("Food:"+getFoodprice());
		System.out.println("Delivery:"+deliveryCharge());
		System.out.println("Total:"+(getFoodprice()+deliveryCharge()));
	}

	
}
