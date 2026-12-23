package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class E_Comarce {

	public static void main(String[] args) {

		List<Integer> productPrice = Arrays.asList(500, 1200, 2500, 800, 3000, 1500, 4500);

		Long totalProduct = productPrice.stream().filter(p -> p > 1000).count();

		System.out.println(productPrice);
		System.out.println("Total Products:" + totalProduct);
	}
}
