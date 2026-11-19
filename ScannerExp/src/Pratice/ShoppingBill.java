package Pratice;

import java.util.Scanner;

public class ShoppingBill {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Name");
		String name = sc.nextLine();

		System.out.println("Enter Quantity");
		int Quantity = sc.nextInt();

		System.out.println("Enter a price per item");
		int price = sc.nextInt();

		int Total = Quantity * price;

		System.out.println("Name  :" + name);
		System.out.println("Quantity  :" + Quantity);
		System.out.println("price per item  :" + price);
		System.out.println("Total : " + Total);
	}
}
