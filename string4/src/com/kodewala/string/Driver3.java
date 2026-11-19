package com.kodewala.string;

public class Driver3 {
	public static void main(String[] args) {
		QueryGenerator generator = new QueryGenerator();
		StringBuilder result = generator.generateQuery(1000000, null);
		System.out.println(result);
	}
}
