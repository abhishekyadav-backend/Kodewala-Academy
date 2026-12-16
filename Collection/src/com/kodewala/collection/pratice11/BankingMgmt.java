package com.kodewala.collection.pratice11;

import java.util.ArrayList;
import java.util.Iterator;

public class BankingMgmt {

	public static void main(String[] args) {

		ArrayList<Integer> transctionsId = new ArrayList<Integer>();

		transctionsId.add(101);
		transctionsId.add(102);
		transctionsId.add(103);
		transctionsId.add(104);
		transctionsId.add(105);

		System.out.println("Before Removing:");
		System.out.println(transctionsId);
		Iterator<Integer> itr = transctionsId.iterator();

		while (itr.hasNext()) {
			Integer id = itr.next();
			if (id == 103) {
				itr.remove();

			}

		}
		System.out.println("After Removing");
		System.out.println(transctionsId);
	}
}
