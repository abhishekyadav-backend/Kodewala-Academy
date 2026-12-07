package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class UniqueTransactions {

	public static void main(String[] args) {

		LinkedHashSet<Integer> tran = new LinkedHashSet<Integer>();

		tran.add(501);
		tran.add(502);
		tran.add(503);
		tran.add(501);
		tran.add(504);
		tran.add(502);
		tran.add(502);
		tran.add(505);

		tran.remove(503);
		for (Integer id : tran) {
			System.out.println(id);
		}

	}
}
