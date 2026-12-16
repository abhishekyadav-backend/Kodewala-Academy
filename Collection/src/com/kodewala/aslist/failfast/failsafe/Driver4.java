package com.kodewala.aslist.failfast.failsafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver4 {

	public static void main(String[] args) {

		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();

		list.add("BLR");
		list.add("DL");
		list.add("AHM");
		list.add("JP");

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {

			String element = (String) itr.next();
			System.out.println(element);

			list.add("mumbai");
		}

	}
}
