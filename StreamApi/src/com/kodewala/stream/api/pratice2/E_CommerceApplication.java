package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class E_CommerceApplication {

	public static void main(String[] args) {

		List<Integer> price = Arrays.asList(500, 1200, 2500, 800, 3000, 1500);

		List<Integer> discounttedPrice = price.stream().filter(p -> p > 1000).map(p -> p * 90 / 100)
				.collect(Collectors.toList());

		System.out.println(discounttedPrice);
	}
}
