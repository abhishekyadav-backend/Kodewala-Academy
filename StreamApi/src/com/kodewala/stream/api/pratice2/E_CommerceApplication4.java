package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class E_CommerceApplication4 {

	public static void main(String[] args) {

		List<Integer> productPrice = Arrays.asList(1000, 2000, 3000, 4000);

		int totalDiscountedAmount = productPrice.stream().map(price -> price * 90 / 100).reduce(0, (a, b) -> a + b);

		System.out.println("Total Discount Amount:" + totalDiscountedAmount);
	}
}
