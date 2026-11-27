package com.kodewala.collection.pratice3;

import java.util.ArrayList;
import java.util.Scanner;

public class Shopping {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		ArrayList<String> cart = new ArrayList<String>();
		
		System.out.println("How many product do you want to add");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 1; i <= n; i++) {
           
			System.out.println("Enter product "+i+":");
			String product = sc.nextLine();
			cart.add(product);
		} 
		System.out.println("Shopping Cart:"+cart);
	}
}
