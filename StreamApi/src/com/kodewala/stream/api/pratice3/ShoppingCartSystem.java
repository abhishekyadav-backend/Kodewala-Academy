package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ShoppingCartSystem {

	public static void main(String[] args) {

		List<Integer> price = Arrays.asList(500, 2000, 3000, 800, 5000, 10000);

		List<Double> discountprice = price.stream().filter(prices -> prices > 1000).map(prices -> prices * 0.90)
				.collect(Collectors.toList());
		System.out.println(discountprice);
	}
}
