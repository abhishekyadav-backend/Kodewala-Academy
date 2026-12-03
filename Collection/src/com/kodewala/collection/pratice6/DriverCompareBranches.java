package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class DriverCompareBranches {

	public static void main(String[] args) {

		Set<Integer> branchA = new HashSet<Integer>();

		branchA.add(201);
		branchA.add(202);
		branchA.add(203);
		branchA.add(204);
		System.out.println("Branch A:" + branchA);

		Set<Integer> branchB = new HashSet<Integer>();

		branchB.add(204);
		branchB.add(202);
		branchB.add(201);
		branchB.add(203);
		System.out.println("Branch B:" + branchB);

		boolean result = branchA.equals(branchB);
		System.out.println("Are both branches having same customer IDs?" + result);
	}
}
