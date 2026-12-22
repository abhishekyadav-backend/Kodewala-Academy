package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class Positive {

	public static void main(String[] args) {

		List<Integer> nubers = new ArrayList<Integer>();

		nubers.add(10);
		nubers.add(20);
		nubers.add(30);
		nubers.add(40);
		nubers.add(50);

		boolean result = nubers.stream().allMatch(n -> n > 0);
		System.out.println("Are all numbers positive ?:" + result);

	}
}
