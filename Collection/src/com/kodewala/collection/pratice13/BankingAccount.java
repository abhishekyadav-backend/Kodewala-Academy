package com.kodewala.collection.pratice13;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BankingAccount {

	public static void main(String[] args) {

		ConcurrentHashMap<Integer, String> bankAccounts = new ConcurrentHashMap<>();
		    
		bankAccounts.put(1001,"Rahul");
		bankAccounts.put(1002,"Amit");
		bankAccounts.put(1003,"Priya");
		bankAccounts.put(1004,"Neha");
		
		System.out.println("Original Banking Accounts:");
		
		for(Map.Entry<Integer,String>entry: bankAccounts.entrySet()) {
			System.out.println(entry.getKey()+":"+entry.getValue());
			
			bankAccounts.put(1002, "Rohit");
			System.out.println("\nAccount 1003 exist:"+bankAccounts.containsKey(1003));
			
			bankAccounts.remove(1004);
			
			System.out.println("\n Final Bank Accounts:");
			
			for(Map.Entry<Integer,String>entry2: bankAccounts.entrySet()) {
			    
				System.out.println(entry2.getKey()+" "+entry2.getValue());
			}
		}
	}
}
