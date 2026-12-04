package com.kodewala.collection.pratice1;

import java.util.ArrayList;
import java.util.Iterator;

public class FlipkartInventory {

	public static void main(String[] args) {

		ArrayList<Integer> productId = new ArrayList<Integer>();

		productId.add(101);
		productId.add(102);
		productId.add(103);
		productId.add(105);
		productId.add(106);

		System.out.println(productId);

		Iterator<Integer> itr = productId.iterator();

		while (itr.hasNext()) {
			Integer id = itr.next();

			if (id % 2 == 0) {
				itr.remove();
			}
		}
		System.out.println("Final Product:" + productId);

		System.out.println("Total Product:" + productId.size());
	}
}
