package com.kodewala.collection.linkedlist1;

import java.util.LinkedList;

public class Driver2 {
  
	public static void main(String[] args) {
		
		LinkedList<String>list = new LinkedList<String>();
		
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");

		list.add(5,"BR");

		System.out.println(list);
		
	}
}
