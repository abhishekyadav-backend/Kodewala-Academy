package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.List;

public class BankingApplication3 {

	public static void main(String[] args) {

		List<Integer> amount = Arrays.asList(1500, 5000, 25000, 800, 12000, 45000, 3000);

		// Find minimum transaction
		int minimum = amount.stream().min(Integer::compareTo).orElse(0);

		// Find maximum transaction
		int maximum = amount.stream().max(Integer::compareTo).orElse(0);

		System.out.println("Minimum transaction:" + minimum);

		System.out.println("Maximum transaction:" + maximum);
	}
}
