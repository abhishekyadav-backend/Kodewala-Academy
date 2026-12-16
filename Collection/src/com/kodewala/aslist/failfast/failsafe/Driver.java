package com.kodewala.aslist.failfast.failsafe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();

		List<String> list1 = Arrays.asList("BLR", "DL", "AHM");

		list1.set(2, "Mysore");
		System.out.println(list1);
	}
}
