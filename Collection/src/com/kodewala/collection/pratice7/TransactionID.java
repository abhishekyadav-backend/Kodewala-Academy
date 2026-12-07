package com.kodewala.collection.pratice7;

import java.util.HashSet;

public class TransactionID {

	public static void main(String[] args) {

		HashSet<Integer> id = new HashSet<Integer>();

		id.add(2001);
		id.add(2002);
		id.add(2003);
		id.add(2004);
		id.add(2005);
		id.add(2003);

		System.out.println("Unique Transction"+id.size());
		System.out.println(id);
		System.out.println("Transction Id  is present:" + id.contains(2004));
	}
}
