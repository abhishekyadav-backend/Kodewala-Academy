package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class MaximumNumber {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<Integer>();

		numbers.add(10);
		numbers.add(50);
		numbers.add(60);
		numbers.add(20);
		numbers.add(30);
		numbers.add(80);

		System.out.println(numbers);
		Integer max = numbers.stream().max(Integer::compareTo).orElse(0);

		System.out.println("Maximum number:" + max);
	}
}
