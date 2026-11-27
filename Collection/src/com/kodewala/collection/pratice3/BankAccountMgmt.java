package com.kodewala.collection.pratice3;

import java.util.ArrayList;

public class BankAccountMgmt {
 
	public static void main(String[] args) {
		
		ArrayList<Integer> acc = new ArrayList<Integer>();
		
		acc.add(54165130);
		acc.add(55897966);
		acc.add(55898979);
		acc.add(558001);
		acc.add(55545445);
		acc.add(50254484);
		acc.add(5123358);
		acc.add(564787800);
		acc.add(511225966);
		acc.add(589783266);
		
		System.out.println("All Account Number:"+acc);
		
		int searchAccount = 558001;
		System.out.println("Search Account:"+searchAccount);
		
		if (acc.contains(searchAccount)) {
			System.out.println("Account Found!");
		}else {
			System.out.println("Account Not Found!");
		} 
		int removeAccount = 511225966;
		System.out.println("Removing Account:"+removeAccount);
		
		if (acc.contains(removeAccount)) {
			
			acc.remove(Integer.valueOf(removeAccount));
			
			System.out.println("Account Removed Successfully");
		}else {
			System.out.println("Account Not Found!");
		}
		System.out.println("Update Account Numbers:"+acc);
		System.out.println("Total Account:"+acc.size());
		
		System.out.println("Even Account Numbers:");
		
		for(int account :acc) {
			
			if (account % 2 ==0) {
				System.out.println(account );
			}
			
		}
	}
}
