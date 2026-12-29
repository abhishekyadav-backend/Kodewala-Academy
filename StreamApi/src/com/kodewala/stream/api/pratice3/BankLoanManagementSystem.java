package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.List;

public class BankLoanManagementSystem {

	public static void main(String[] args) {

		List<Integer> transction = Arrays.asList(1500, 5000, 1799, 400, 100, 80000);

		 transction.stream().filter(t -> t >= 5000).forEach(System.out::println);
	}

}
