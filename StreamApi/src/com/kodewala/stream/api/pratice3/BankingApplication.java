package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.List;

public class BankingApplication {

	public static void main(String[] args) {

		List<Integer> lonanAmount = Arrays.asList(25000, 80000, 150000, 40000, 60000, 200000, 90000, 30000);

		lonanAmount.stream().filter(amount -> amount > 50000).sorted().limit(3).forEach(System.out::println);
	}
}
