package com.kodewala.collection.pratice7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>(
				Arrays.asList("apple", "banana", "apple", "Cherry", "banana", "date"));

		Set<String> hashSet = new HashSet<>(list);
		System.out.println("HashSet:" + hashSet);

		Set<String> linkSet = new LinkedHashSet<String>(list);
		System.out.println("LinkedHashSet:" + linkSet);

	}
}
