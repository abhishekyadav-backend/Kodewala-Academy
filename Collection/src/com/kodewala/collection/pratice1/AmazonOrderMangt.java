package com.kodewala.collection.pratice1;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class AmazonOrderMangt {

	public static void main(String[] args) {

		ArrayList<Integer> oderId = new ArrayList<Integer>();

		oderId.add(101);
		oderId.add(102);
		oderId.add(103);
		oderId.add(101);
		oderId.add(102);
		oderId.add(105);

		System.out.println("Original Orders:" + oderId);

		LinkedHashSet<Integer> uniqueOrder = new LinkedHashSet<>(oderId);

		ArrayList<Integer> finalOrders = new ArrayList<Integer>(uniqueOrder);

		System.out.println("Final Order:" + finalOrders);
	}
}
