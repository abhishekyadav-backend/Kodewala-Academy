package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication8 {

	public static void main(String[] args) {

		List<Integer> transctions = Arrays.asList(500, 1200, 2500, 3000,800);

		Integer totalAmount = transctions.stream().reduce(0, (a, b) -> a + b);

		System.out.println("Total Tansction Amount:" + totalAmount);
	}
}
