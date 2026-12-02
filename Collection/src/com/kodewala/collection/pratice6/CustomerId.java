package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class CustomerId {

	public static void main(String[] args) {

		Set<Integer> customerId = new HashSet<Integer>();

		customerId.add(201);
		customerId.add(202);
		customerId.add(203);
		customerId.add(201);
		customerId.add(204);
		customerId.add(202);
		customerId.add(205);
		System.out.println(customerId);

		if (customerId.contains(203)) {
			System.out.println("Is 203 exist?");
		} else {
			System.out.println("Is not exist");
		} 
		customerId.remove(202);
		System.out.println("Final Customer IDs:"+customerId);

	}
}
