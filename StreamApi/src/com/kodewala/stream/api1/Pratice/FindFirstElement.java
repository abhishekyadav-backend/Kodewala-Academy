package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class FindFirstElement {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<Integer>();

		numbers.add(100);
		numbers.add(200);
		numbers.add(300);
		numbers.add(400);
		numbers.add(500);

		Integer first = numbers.stream().findFirst().orElse(1);

		System.out.println("First element:" + first);
	}
}