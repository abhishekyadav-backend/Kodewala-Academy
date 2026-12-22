package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class Driver5 {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<Integer>();

		numbers.add(10);
		numbers.add(50);
		numbers.add(80);
		numbers.add(120);
		numbers.add(30);

		boolean result = numbers.stream().anyMatch(n -> n > 100);

		System.out.println("Is any greater than than 100 ?:" + result);
	}
}
