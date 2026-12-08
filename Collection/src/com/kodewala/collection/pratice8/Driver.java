package com.kodewala.collection.pratice8;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>();

		set.add("Banglore");
		set.add("mumbai");
		set.add("Mysore");
		set.add("Delhi");
		set.add("Ddn");
		set.add("Mysore");
		
		System.out.println(set);
	}
}