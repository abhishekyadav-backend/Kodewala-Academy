package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class TotalElements {

	public static void main(String[] args) {

		List<Integer> number = new ArrayList<Integer>();

		number.add(10);
		number.add(20);
		number.add(30);
		number.add(40);
		number.add(50);

		long count = number.stream().count();
		System.out.println(count);
	}
}
