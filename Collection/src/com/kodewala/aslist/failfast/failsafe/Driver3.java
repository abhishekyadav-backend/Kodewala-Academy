package com.kodewala.aslist.failfast.failsafe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver3 {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();

		list.add("Delhi");
		list.add("Banglore");
		list.add("Gurugram");
		list.add("Ahmedabad"); // modeCount = 5 , expectedModeCount = 4

		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) {

			String element = itr.next();
			// remove the element at index 2nd
			
			list.remove(2);
			System.out.println(element);
		}

	}
}
