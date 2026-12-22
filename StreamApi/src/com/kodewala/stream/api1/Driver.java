package com.kodewala.stream.api1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Take find the city name starts with 'M'
public class Driver {

	public static void main(String[] args) {
		// Storage
		List<String> list = new ArrayList<String>();

		list.add("BLR");
		list.add("CH");
		list.add("Hyd");
		list.add("Mum");
		list.add("AHM");
		list.add("Mysore");

		// processing ---> business logice
		for (String city : list) {
			if (city.startsWith("M")) {
				System.out.println(city);
			}
		}
		// java 8 onwards --->Stream API
		Stream<String> stream = list.stream(); // converting collection to stream

		// Transformed all the element to lower case
		Stream<String> transformedStream = stream.map(city -> city.toLowerCase());

		// find the city start with 'm'
		Stream<String> filterStream = transformedStream.filter(c -> c.startsWith("m"));

		List<String> result = filterStream.collect(Collectors.toList());

		System.out.println(result);

	}
}
