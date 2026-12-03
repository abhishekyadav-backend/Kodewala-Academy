package com.kodewala.collection.pratice6;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DriverConvertArray {

	public static void main(String[] args) {

		Set<Integer> customerId = new HashSet<Integer>();

		customerId.add(501);
		customerId.add(502);
		customerId.add(503);
		customerId.add(504);
		customerId.add(505);
		customerId.add(501);
		customerId.add(502);

		System.out.println("HashSet:" + customerId);

		Integer[] arr = customerId.toArray(new Integer[0]);
		System.out.println("Array:" + Arrays.toString(arr));

		System.out.println("Array Length:" + arr.length);
	}
}
