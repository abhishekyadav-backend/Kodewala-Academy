package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication4 {

	public static void main(String[] args) {

		List<Integer> transction = Arrays.asList(1200, 5000, 2500, 8000, 3000);

		int maximumTransction = transction.stream().max(Integer::compareTo).orElse(0);

		System.out.println("Maximum Transction:" + maximumTransction);
	}
}
