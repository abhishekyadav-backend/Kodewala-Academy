package com.kodewala.collection.treemap;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class Driver {

	public static void main(String[] args) {

		Employee e1 = new Employee("Sidharthan", "#89cefwij");
		Employee e2 = new Employee("Sidharthan", "#8fwij");

		Employee e3 = new Employee("Ssnjayan", "#89cefwij");

		Map<Employee, String> map = new TreeMap<Employee, String>();

		map.put(e1, "Value 1");
		map.put(e2, "Value 2");
		map.put(e3, "Some value");

		for (Entry<Employee, String> e : map.entrySet()) {
			System.out.println("Key: " + e.getKey());
			System.out.println("Value: " + e.getValue());
		}

	}
}
