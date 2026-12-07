package com.kodewala.collection.set1;

import java.util.HashSet;

public class Driver2 {

	public static void main(String[] args) {

		String element = "CH";
		int hash = element.hashCode();
		System.out.println(hash);

		// bitwise AND operator hash & (N-1)---->65864 & 15 ---> 0 to 15 -->4th

		int spreadHash = hash ^ (hash >>> 16);

		int index = spreadHash & 15;// till java 7
		System.out.println(index);

		// default capacity : 16 (index = 0 to 15 )
		HashSet<String> set = new HashSet<String>(16);

		set.add("BLR");
		set.add("CH");
		set.add("DL");
		set.add("BLR");
		set.add("AHM");
		set.add("CG");

		System.out.println(set);
	}
}
