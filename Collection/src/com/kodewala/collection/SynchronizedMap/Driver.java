package com.kodewala.collection.SynchronizedMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {

	public static void main(String[] args) {

		Map<String, Integer> productPriceMap = new HashMap<String, Integer>();

		productPriceMap.put("iPhone18", new Integer(180000));
		productPriceMap.put("Samsung", new Integer(120000));
		productPriceMap.put("LG", new Integer(340000));
		productPriceMap.put("Sony2345", new Integer(200000));

		Map<String, Integer> productPriceMapSync = Collections.synchronizedMap(productPriceMap);

		productPriceMapSync.put("iPhone18", new Integer(190000));
		productPriceMapSync.get("iPhone18");

		System.out.println(productPriceMap);
	}
}
