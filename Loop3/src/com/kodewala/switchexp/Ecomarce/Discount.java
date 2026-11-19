package com.kodewala.switchexp.Ecomarce;

public class Discount {

	public static void main(String[] args) {
		String customerType = args[0];
		int amount = Integer.parseInt(args[1]);
		Discount discount = new Discount();
		double dis = discount.calculateDiscount(customerType, amount);
		System.out.println("Amount :" + amount);
		System.out.println("customerType :" + customerType);
		System.out.println("Discount :" + dis);
		System.out.println("Amount after discount :" + (amount - dis));

	}

	double calculateDiscount(String customerType, int amount) {

		double discount = 0;
		if (amount >= 1000) {
			switch (customerType) {
			case "Gold":
				discount = amount * 20.0/100;
				break;
			case "Silver":
				discount = amount * 10.0/100;
			case "Regular":
				discount = amount * 5.0/100;
				break;
			default:
				System.out.println("please Enter a valid Type");
			}
		}
		if (discount > 2500) {
			discount = 2500;
		}
		return discount;
	}
	
}
