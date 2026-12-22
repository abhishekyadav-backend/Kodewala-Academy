package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class LowerCase {

	public static void main(String[] args) {

		List<String> names = new ArrayList<String>();

		names.add("ABHISHEK");
		names.add("RAHUL");
		names.add("AMIT");
		names.add("ROHIT");

		names.stream().map(name -> name.toLowerCase()).forEach(System.out::println);
	}
}
