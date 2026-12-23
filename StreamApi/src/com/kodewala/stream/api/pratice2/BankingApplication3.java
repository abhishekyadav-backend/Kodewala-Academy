package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication3 {

	public static void main(String[] args) {

		List<Integer> transctions = Arrays.asList(500, 1200, 2500, 3000, 1500,800);

		int totalAmount = transctions.stream().filter(amount -> amount > 1000).mapToInt(amount -> amount).sum();

		System.out.println("Total transcction Amount:" + totalAmount);
	}
}
