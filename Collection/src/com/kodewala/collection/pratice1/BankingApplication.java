package com.kodewala.collection.pratice1;

import java.util.Iterator;
import java.util.Scanner;

public class BankingApplication {
  
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter Number of transcation");
		int size = sc.nextInt();
		
		int []transactions = new int[size];
		
		int totalAmount = 0;
		
		System.out.println("Enter transcation amount:");
		for(int i = 0;i<transactions.length;i++) {
			
			transactions[i] = sc.nextInt();
			totalAmount  = totalAmount+transactions[i];
		} 
		System.out.println("Transcation History:");
		
		for(int i = 0; i<transactions.length;i++) {
			System.out.println("Transcation"+(i+1)+":"+transactions[i]);
		} 
		System.out.println("Total Transcation Amount:"+totalAmount);
		
		sc.close();
	}
}
