package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class Transaction {

	public static void main(String[] args) {

		Set<Integer> transactionId = new HashSet<Integer>();

		transactionId.add(1001);
		transactionId.add(1002);
		transactionId.add(1003);
		transactionId.add(1001);
		transactionId.add(1004);
		transactionId.add(1002);
		transactionId.add(1005);

		System.out.println(transactionId);

		System.out.println("transactionId:" + transactionId.size());
	}
}
