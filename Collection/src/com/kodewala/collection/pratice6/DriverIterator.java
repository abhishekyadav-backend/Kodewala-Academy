package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class DriverIterator {

	public static void main(String[] args) {

		Set<Integer> employeeId = new HashSet<Integer>();

		employeeId.add(101);
		employeeId.add(102);
		employeeId.add(103);
		employeeId.add(104);
		employeeId.add(105);

		System.out.println("Before removal:" + employeeId);
		employeeId.remove(103);
		System.out.println(employeeId);
		System.out.println("Final Size:" + employeeId.size());
	}
}
