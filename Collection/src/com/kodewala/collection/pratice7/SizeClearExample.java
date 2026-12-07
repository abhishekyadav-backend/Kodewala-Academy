package com.kodewala.collection.pratice7;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;

public class SizeClearExample {

	public static void main(String[] args) {

		Set<String> color = new HashSet<String>();

		color.add("red");
		color.add("green");
		color.add("blue");
		color.add("red");
		color.add("red");

		System.out.println("Set:" + color);
		System.out.println("Size:" + color.size());
		System.out.println("Is empty?" + color.isEmpty());

		color.clear();

		System.out.println("After Clear:" + color);

		System.out.println("Size:" + color.size());
		System.out.println("Is empty?" + color.isEmpty());

	}
}
