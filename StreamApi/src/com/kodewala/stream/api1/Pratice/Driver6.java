package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Driver6 {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<Integer>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(10);
		numbers.add(30);
		numbers.add(20);
		numbers.add(40);

		Set<Integer> result = numbers.stream().collect(Collectors.toSet());

		System.out.println(result);
	}
}
