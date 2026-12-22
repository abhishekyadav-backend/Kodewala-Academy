package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class Remove {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<Integer>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(20);
		numbers.add(40);
		numbers.add(30);

		numbers.stream().distinct().forEach(System.out::println);
	}
}
