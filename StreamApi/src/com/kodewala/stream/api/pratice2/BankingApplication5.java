package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication5 {

	public static void main(String[] args) {

		List<Integer> transctions = Arrays.asList(500, 1200, 2500, 800, 3000);

		boolean result = transctions.stream().anyMatch(amount -> amount > 2000);

		System.out.println("Is any transction above 2000?:" + result);
	}
}
