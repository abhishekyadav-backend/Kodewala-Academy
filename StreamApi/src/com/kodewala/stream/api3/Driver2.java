package com.kodewala.stream.api3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.SortedMap;

public class Driver2 {

	public static void main(String[] args) {

		List<String> input = Arrays.asList("Banglore", "Chennai", "Hyderabad", "Pune", "Banglore");

		// Remove the duplicate
		// input.stream().distinct().forEach(w->System.out.println(w));

		// take only first 3 elements -->limit()
		// input.stream().limit(3).forEach(w->System.out.println(w));

		// do not take first N element. N = 2
		// input.stream().skip(2).forEach(w->System.out.println(w));

		// sort the elements

		// input.stream().sorted().forEach(w->System.out.println(w));

		// Sort by length
		input.stream().sorted((a, b) -> b.length() - a.length()).forEach(w -> System.out.println(w));

	}
}
