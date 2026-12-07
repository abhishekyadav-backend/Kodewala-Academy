package com.kodewala.collection.pratice7;

import java.util.HashSet;

public class UniqueCustomer {

	public static void main(String[] args) {

		HashSet<Integer> cu = new HashSet<>();

		cu.add(1001);
		cu.add(1002);
		cu.add(1003);
		cu.add(1004);
		
		boolean result = cu.add(1002);

		System.out.println(cu);
		System.out.println(result);
	}
}
