package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Uppercase2 {

	public static void main(String[] args) {

		List<String> produccts = new ArrayList<String>();

		produccts.add("laptop");
		produccts.add("mobile");
		produccts.add("keybord");
		produccts.add("mouse");

		List<String> result = produccts.stream().map(producct -> producct.toUpperCase()).collect(Collectors.toList());

		result.forEach(System.out::println);
	}
}
