package com.kodewala.collection.pratice7;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ContainsExample {

	public static void main(String[] args) {

		Set<String> fruits = new HashSet<>();

		fruits.add("apple");
		fruits.add("banana");
		fruits.add("Cherry");
		
		System.out.println(fruits.contains("banana"));
		System.out.println(fruits.contains("mango"));  
		
		String search = "cherry";
		
		if (fruits.contains(search)) {
			System.out.println(search+"is present in the set");
		}else {
			System.out.println(search+"is NOT present in the set");
		} 
		System.out.println(fruits.contains("Apple"));
		
		List<String>toCheck = Arrays.asList("apple","grape");
		
		System.out.println(fruits.contains(toCheck));
	}
}
