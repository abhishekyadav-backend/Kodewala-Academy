package com.kodewala.collection.map;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {

		Set<String> set = new HashSet<String>();
		set.add("xyz");
		System.out.println();

		Map<String, String> map = new HashMap<String, String>();

		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "VPT");
		map.put("GJ", "Gandhinagar");
		map.put("GJ", "Gandhinagar");
		map.put("PB", "CG");
		map.put("HR", "CG");

		System.out.println(map);

	}
}
