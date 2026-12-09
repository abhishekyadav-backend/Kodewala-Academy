package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class DriverCustomerSystem {

	public static void main(String[] args) {

		LinkedHashSet<CustomerSystem> customerSystems = new LinkedHashSet<CustomerSystem>();

		customerSystems.add(new CustomerSystem(101, "Rahul"));
		customerSystems.add(new CustomerSystem(102, "Amit"));
		customerSystems.add(new CustomerSystem(103, "Priya"));
		customerSystems.add(new CustomerSystem(101, "Rahul"));
		
		System.out.println("Banking Customer Records");
		
		 for (CustomerSystem cu:customerSystems ) {
			 cu.displayCustomer();
		 } 
		 System.out.println("Total Customer:"+customerSystems.size());
	}
}
