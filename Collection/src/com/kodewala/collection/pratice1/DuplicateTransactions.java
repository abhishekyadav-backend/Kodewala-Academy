package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class DuplicateTransactions {

	public static void main(String[] args) {

		ArrayList<Integer> transactions = new ArrayList<Integer>();

		transactions.add(5000);
		transactions.add(2000);
		transactions.add(5000);
		transactions.add(3000);
		transactions.add(2000);
		transactions.add(7000);
		transactions.add(9000);
		System.out.println("Transaction:"+transactions);
		
		ArrayList<Integer>duplicates = new ArrayList<>();
		
		for(int i = 0;i<transactions.size();i++)
		{
			for(int j = i + 1;j < transactions.size();j++) {
				
				if (transactions.get(i).equals(transactions.get(j))) {
					
					 if (!duplicates.contains(transactions.get(i))) {
						 
						 duplicates.add(transactions.get(i));
					 } 
					 break;
				}
			}
		}
        
		System.out.println(" Duplicate Transction:"+duplicates);
	} 
	
}
