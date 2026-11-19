package Pratice;

import java.util.Scanner;

public class SwiggyFoodOrder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Customer name");
		String Customername = sc.nextLine();

		System.out.println("Food name");
		String Foodname = sc.nextLine();

		System.out.println("Quantity");
		int Quantity = sc.nextInt();
		// sc.nextLine();

		System.out.println("Price per item ");
		int price = sc.nextInt();

		int total = price * Quantity;

		System.out.println("Customer name :" + Customername);
		System.out.println("Foodname :" + Foodname);
		System.out.println("Quantity :" + Quantity);
		System.out.println("Price per item :" + price);
		System.out.println("Total :" + total);

	}
}
