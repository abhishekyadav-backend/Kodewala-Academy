package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication {

	public static void main(String[] args) {

		List<Integer> transctions = Arrays.asList(500, 1500, 2000, 3500, 800, 4500);

		transctions.stream().filter(n -> n > 1000).forEach(System.out::println);
	}
}
