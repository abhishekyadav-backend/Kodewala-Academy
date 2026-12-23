package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication6 {

	public static void main(String[] args) {

		List<Integer> transctions = Arrays.asList(1500, 2500, 4000, 5000);

		boolean result = transctions.stream().allMatch(amount -> amount > 1000);

		System.out.println("Are all transactions above 1000 ?" + result);
	}
}
