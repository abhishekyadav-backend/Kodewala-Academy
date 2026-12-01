package com.kodewala.collection.pratice4;

import java.util.LinkedList;

public class TransactionID {

	public static void main(String[] args) {

		LinkedList<Integer> id = new LinkedList<Integer>();

		id.add(101);
		id.add(102);
		id.add(103);
		id.add(104);
		id.add(105);

		System.out.println("All Transaction ID:" + id);

		id.addFirst(100);
		System.out.println(id);

		id.add(6, 106);
		System.out.println(id);

		id.remove(103);
		System.out.println(id);

		id.contains(104);
		System.out.println(id);
	}
}
