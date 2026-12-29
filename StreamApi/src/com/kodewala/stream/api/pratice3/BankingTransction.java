package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BankingTransction {

	public static void main(String[] args) {

		List<Integer> transction = Arrays.asList(500, 2000, 5000, 2000, 800, 7000, 5000, 3000, 1000, 7000);

		transction.stream().filter(t -> t > 1000).distinct().sorted(Comparator.reverseOrder())
				.forEach(System.out::println);
	}
}
