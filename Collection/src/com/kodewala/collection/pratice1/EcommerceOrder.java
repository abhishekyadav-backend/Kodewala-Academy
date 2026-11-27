package com.kodewala.collection.pratice1;

import java.util.Scanner;

public class EcommerceOrder {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of products:");
		int size = sc.nextInt();

		int[] prices = new int[size];

		int totalAmount = 0;

		System.out.println("Enter product prices:");

		for (int i = 0; i < prices.length; i++) {

			prices[i] = sc.nextInt();

			totalAmount = totalAmount + prices[i];
		}

		System.out.println("Product Prices:");

		for (int i = 0; i < prices.length; i++) {

			System.out.println(prices[i]);
		}

		System.out.println("Total Order Amount: " + totalAmount);

		sc.close();
	}
}