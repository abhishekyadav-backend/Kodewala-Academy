package com.kodewala.aslist.failfast.failsafe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver2 {
  
	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("Banglore");

		List<String> list1 = Arrays.asList("BLR", "DL", "AHM");

		list1.set(2, "Mysore");
		System.out.println(list1);
		
		List<String> unmodfiableList = Collections.unmodifiableList(list);
		
		unmodfiableList.set(0,"something");
	}
}
