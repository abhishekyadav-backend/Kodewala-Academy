package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class BankCustomerRecords {

	public static void main(String[] args) {

		LinkedHashSet<Integer> record = new LinkedHashSet<>();

		record.add(101);
		record.add(102);
		record.add(103);
//		record.add(104);
//		record.add(105);
//
		// Adding duplicates
		record.add(102);
		record.add(104);

		// Removing customer
		record.remove(103);
		
		// Checking empty or notF
         System.out.println("Is set empty?"+record.isEmpty());
         
         System.out.println("Customer record");
         
         for(Integer id:record) {
        	    
        	 System.out.println("After clear:"+id);
         } 
         record.clear();
         System.out.println("After clear:"+record);
         System.out.println("Is set empty?"+record.isEmpty());
	}
}
