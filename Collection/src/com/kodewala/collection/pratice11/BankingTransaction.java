package com.kodewala.collection.pratice11;

import java.util.HashSet;
import java.util.Iterator;

public class BankingTransaction {
	public static void main(String[] args) {

		HashSet<Integer> transctionIds = new HashSet<>();

		transctionIds.add(101);
		transctionIds.add(102);
		transctionIds.add(103);
		transctionIds.add(104);

		Iterator<Integer> itr = transctionIds.iterator();

		while (itr.hasNext()) {
			Integer id = itr.next();
			System.out.println(id);
		}
	}
}