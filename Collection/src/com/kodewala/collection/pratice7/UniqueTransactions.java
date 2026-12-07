package com.kodewala.collection.pratice7;

import java.util.HashSet;

public class UniqueTransactions {
	public static void main(String[] args) {

		HashSet<Integer> transctionId = new HashSet<Integer>();

		transctionId.add(101);
		transctionId.add(102);
		transctionId.add(103);
		transctionId.add(101);
		transctionId.add(104);
		transctionId.add(102);

		System.out.println(transctionId);

		System.out.println(transctionId.size());
	}
}