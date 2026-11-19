package com.kodewala.scan;

import java.util.Scanner;

public class Driver {
 
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("please enter the name");
		String name = sc.nextLine();
		
		System.out.println("pls enter  price .....");
		int price = sc.nextInt();
		sc.nextLine();
		
		System.out.println("pls enter delivery address...");
		String address = sc.nextLine();
		
		System.out.println("Name is  :"+name);
		System.out.println("price is :"+price);
		System.out.println("Address is :"+address);
		
		sc.close();
	}
}
