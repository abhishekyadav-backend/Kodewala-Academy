package com.kodewala.collection.pratice6;

import java.security.AllPermission;
import java.util.HashSet;
import java.util.Set;

public class DriverBranchTransaction {

	public static void main(String[] args) {

		Set<Integer> branchA = new HashSet<Integer>();

		branchA.add(101);
		branchA.add(102);
		branchA.add(103);
		branchA.add(104);

		Set<Integer> branchB = new HashSet<Integer>();

		branchB.add(103);
		branchB.add(104);
		branchB.add(105);
		branchB.add(106);

		Set<Integer> commonIds = new HashSet<Integer>(branchA);

		commonIds.retainAll(branchB);
		System.out.println("Common Ids:"+commonIds);
          
		Set<Integer>allIds = new HashSet<Integer>(branchA);
		allIds.addAll(branchB);
		
		System.out.println("All IDs:"+allIds);
	
	}
}
