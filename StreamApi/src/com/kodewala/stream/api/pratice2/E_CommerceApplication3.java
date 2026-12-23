package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class E_CommerceApplication3 {

	public static void main(String[] args) {

		List<Integer> productprice = Arrays.asList(500, 1200, 2500, 800, 3000, 1500);

		Integer result = productprice.stream().filter(p -> p > 1000).findFirst().orElse(0);

		System.out.println("First Product Price Above 1000:" + result);
	}
}
