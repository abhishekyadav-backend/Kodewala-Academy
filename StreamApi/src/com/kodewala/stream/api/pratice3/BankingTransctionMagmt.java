package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.List;

public class BankingTransctionMagmt {

	public static void main(String[] args) {

		List<Integer> transction = Arrays.asList(1000, 2000, 3000, 4000, 5000);

		int total = transction.stream().reduce(0, (a, b) -> a + b);

		System.out.println("Total transction Amount:" + total);
	}
}
