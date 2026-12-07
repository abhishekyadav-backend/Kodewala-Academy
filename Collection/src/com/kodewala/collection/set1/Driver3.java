package com.kodewala.collection.set1;

import java.util.HashSet;
import java.util.Set;

public class Driver3 {

	public static void main(String[] args) {

		Set<String> set = new HashSet<String>();

		set.add("BLR");
		set.add("Delhi");
		set.add("Mumbai");
		set.add("Hyderabad");
		set.add("Ahmedabad");
		set.add("Mysore");
		set.add("Ahmedabad");

		System.out.println(set);
	}
}
