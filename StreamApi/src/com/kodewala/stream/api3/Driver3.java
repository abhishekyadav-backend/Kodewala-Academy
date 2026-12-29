package com.kodewala.stream.api3;

import java.util.Arrays;
import java.util.List;

public class Driver3 {

	public static void main(String[] args) {

		List<Integer> salary = Arrays.asList(25000, 30000, 40000, 6746378, 60000, 90000, 100000, 25000, 30000, 6746378,
				60000, 90000, 100000);

		salary.stream().distinct().sorted((a, b) -> b.compareTo(b)).forEach(System.out::println);

	}
}
