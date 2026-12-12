package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class MapPractice3 {

	public static void main(String[] args) {

		Map<Integer, Integer> productId = new HashMap<Integer, Integer>();

		productId.put(501, 20);
		productId.put(502, 50);
		productId.put(503, 10);

		System.out.println("Product 502 Stock:" + productId.getOrDefault(502, 0));
		System.out.println("Product 504 Stock" + productId.getOrDefault(504, 0));

		System.out.println("All products" + productId);
	}
}
