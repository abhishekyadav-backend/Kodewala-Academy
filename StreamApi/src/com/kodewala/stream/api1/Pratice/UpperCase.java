package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class UpperCase {

	public static void main(String[] args) {
		
		List<String> names = new ArrayList<String>();
		
		names.add("abhishek");
		names.add("abhi");
		names.add("rohit");
		names.add("sonu");
		
		names.stream().map(name->name.toUpperCase()).forEach(System.out::println);
	}
}
