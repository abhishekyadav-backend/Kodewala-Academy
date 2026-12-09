package com.kodewala.collection.pratice8;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class PaymentSystem {

	public static void main(String[] args) {

		LinkedHashSet<Integer> payment = new LinkedHashSet<Integer>();

		System.out.println("Transaction IDs:");
		payment.add(9001);
		payment.add(9002);
		payment.add(9003);
		payment.add(9001);
		payment.add(9004);

		payment.remove(9002);
		payment.add(9002);

		for (Integer pay : payment) {
			System.out.println(pay);
		}

	}
}
