package com.kodewala.collection.pratice1;

import java.util.Iterator;
import java.util.Scanner;

public class InventoryManagement {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter a number of product :");
		int size = scanner.nextInt();

		int[] stock = new int[size];
		int totalStock = 0;

		System.out.println("Enter product stock quantities:");

		for (int i = 0; i < stock.length; i++) {
			stock[i] = scanner.nextInt();

			totalStock = totalStock + stock[i];
		}
		System.out.println("\n product stock Details:");

		for (int i = 0; i < stock.length; i++) {

			System.out.println("product " + (i + 1) + ":" + stock[i]);
		} 
		System.out.println("\n Total Available Stock:"+totalStock);
		System.out.println("\n low Stock product :");
		
		for(int i = 0;i<stock.length;i++) {
			
			if (stock[i]<20) {
				System.out.println("Product"+(i+1)+":"+stock[i]);
			}
		}
		scanner.close();
	}
}
