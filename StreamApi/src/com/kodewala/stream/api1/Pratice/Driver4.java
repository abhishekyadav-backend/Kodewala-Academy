package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class Driver4 {

	// Get the first 3 elements using limit()
	
	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<Integer>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(10);
		numbers.add(10);
		numbers.add(10);

		numbers.stream().limit(3).forEach(System.out::println);
	}
}
