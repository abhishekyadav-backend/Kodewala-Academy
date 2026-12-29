package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class E_Commerce {

	public static void main(String[] args) {

		List<Integer> price = Arrays.asList(500, 2500, 1500, 800, 5000, 3000, 7000, 1200, 900);

		price.stream().filter(p -> p > 1000).sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
	}
}
