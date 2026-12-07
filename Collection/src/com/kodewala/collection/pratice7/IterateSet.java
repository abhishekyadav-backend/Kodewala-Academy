package com.kodewala.collection.pratice7;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IterateSet {

	public static void main(String[] args) {

		Set<String> citites = new HashSet<>();

		citites.add("Bengaluru");
		citites.add("Mumbai");
		citites.add("Delhi");
		citites.add("Chennai");
        
		// (a) Enhanced for-each loop
		System.out.println("For-each loop");
		for (String city : citites) {
			System.out.println(city);
		}
		// (b) Iterator
		System.out.println("\nIterator");

		Iterator<String> it = citites.iterator();

		while (it.hasNext()) {
			String city = it.next();
			System.out.println(city);
		}   
		System.out.println("\n Method referance");
		citites.forEach(System.out:: println);
	}
}
