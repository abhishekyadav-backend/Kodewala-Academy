package com.kodewala.constructor.practice;

import java.util.Map;
import java.util.TreeMap;

public class Driver {
	public static void main(String[] args) {

		Employee e1 = new Employee("Abhi", "101");
		Employee e2 = new Employee("Abhi", "101");
		Employee e3 = new Employee("Abhi", "101");
		
		Map<Integer, String> emp = new TreeMap<Integer, String>();
		
		   emp.put(e1,"Same Value");
	}
}