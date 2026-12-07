package com.kodewala.collection.hasset2;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

		Set<String> set = new HashSet<String>();

		set.add("BLR1"); // 1st
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12"); // 12th element

		System.out.println(set);

		set.add("BLR13"); // 13th element
	}
}
