package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class BlockedTransactionSystem {

	public static void main(String[] args) {

		LinkedHashSet<Integer> transction = new LinkedHashSet<Integer>();
         System.out.println("Blocked Transaction IDs:");
		transction.add(7001);
		transction.add(7002);
		transction.add(7003);
		transction.add(7004);
		transction.add(7005);
		transction.add(7002);

		transction.remove(7003);
		System.out.println("Is 7002 blocked?"+transction.contains(7002));
		System.out.println("Total Blocked transctions:"+transction.size());

		for (Integer tr : transction) {
			System.out.println(tr);
		}
	}
}
