package com.kodewala.string;

public class StringBuffeerExample2 {

	public static void main(String[] args) {

		StringBuffer sb = new StringBuffer("Welcome to");
		sb.insert(10, " Kodewala Academy!");

		System.out.println(sb);
	}
}
