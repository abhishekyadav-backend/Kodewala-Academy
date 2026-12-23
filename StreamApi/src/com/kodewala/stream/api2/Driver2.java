package com.kodewala.stream.api2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver2 {

	public static void main(String[] args) {

		List<Integer> input = Arrays.asList(2, 3, 4, 6, 8, 1, 6, 4, 3);
		
		Stream<Integer> stream = input.stream();

		List<Integer> output = stream.filter(n->n%2==0).map(n->n*5).collect(Collectors.toList());

		
		System.out.println(output);

		Stream<Integer>stream2 = input.stream();
		stream2.filter(n->n%2==0).map(n->n*5).forEach(n->System.out.println(n)); 
		
		long total = input.stream().filter(n->n%2==0).map(n->n*5).count();
		System.out.println(total);
	}
}
