package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) {

		List<Integer> number = Arrays.asList(10, 15, 20, 25, 30);
		number.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
	}
}
