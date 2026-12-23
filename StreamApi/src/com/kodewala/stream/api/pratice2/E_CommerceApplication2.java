package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class E_CommerceApplication2 {

	public static void main(String[] args) {

		List<Integer> productPrice = Arrays.asList(1200, 500, 2500, 800, 3000);

		int minimum = productPrice.stream().min(Integer::compareTo).orElse(0);

		System.out.println(minimum);
	}
}
