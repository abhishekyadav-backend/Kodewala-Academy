package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class Driver3 {

	public static void main(String[] args) {

		List<String> names = new ArrayList<String>();

		names.add("Abhishek");
		names.add("Rahul");
		names.add("Amit");
		names.add("Rohit");
		names.add("Priyanshu");

		names.stream().filter(name -> name.length() > 5).forEach(System.out::println);
	}
}
