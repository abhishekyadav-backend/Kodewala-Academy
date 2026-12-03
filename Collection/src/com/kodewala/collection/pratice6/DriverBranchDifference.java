package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class DriverBranchDifference {

	public static void main(String[] args) {

		Set<Integer> branchA = new HashSet<Integer>();

		branchA.add(101);
		branchA.add(102);
		branchA.add(103);
		branchA.add(104);
		branchA.add(105);
		System.out.println("BranchA:" + branchA);

		Set<Integer> branchB = new HashSet<Integer>();

		branchB.add(103);
		branchB.add(104);
		branchB.add(106);
		branchB.add(107);
		System.out.println("BranchA B:" + branchB);

		Set<Integer> branchAOnly = new HashSet<Integer>(branchA);

		branchAOnly.removeAll(branchB);
		System.out.println("Branch A only:" + branchAOnly);
	}
}
