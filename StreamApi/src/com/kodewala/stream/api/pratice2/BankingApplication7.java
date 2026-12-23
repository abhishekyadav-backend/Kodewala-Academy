package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;

public class BankingApplication7 {

	public static void main(String[] args) {

		List<Integer> transction = Arrays.asList(500, 1200, 2500, 800, 3000, 1500);

		Integer result = transction.stream().filter(t -> t > 2000).findAny().orElse(0);

		System.out.println("Matching Transctio:"+result);
	}
}
