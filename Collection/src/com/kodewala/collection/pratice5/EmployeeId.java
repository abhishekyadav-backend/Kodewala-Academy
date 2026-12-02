package com.kodewala.collection.pratice5;

import java.util.HashSet;
import java.util.Set;

public class EmployeeId {

	public static void main(String[] args) {

		Set<Integer> id = new HashSet<Integer>();
		id.add(101);
		id.add(102);
		id.add(103);
		id.add(104);
		id.add(101);
		id.add(105);
		id.add(102);
		id.add(106);
		id.add(103);

		System.out.println("Unique Employee IDs:" + id);

		System.out.println("Employee 105 Exits:" + id.contains(105));

		id.remove(102);
		System.out.println("Removing 102");
		System.out.println(id);
		System.out.println("Total Employee:" + id.size());

	}
}
