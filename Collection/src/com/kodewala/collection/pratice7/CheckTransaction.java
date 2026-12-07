package com.kodewala.collection.pratice7;

import java.util.HashSet;

public class CheckTransaction {

	public static void main(String[] args) {

		HashSet<Integer> tr = new HashSet<Integer>();

		tr.add(5001);
		tr.add(5002);
		tr.add(5003);
		tr.add(5004);
		tr.add(5005);

		System.out.println("Is 5003 present?" + tr.contains(5003));

		System.out.println("Is 5008 present?" + tr.contains(5008));
	}
}
