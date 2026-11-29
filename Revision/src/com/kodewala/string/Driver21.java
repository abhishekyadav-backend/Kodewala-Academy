package com.kodewala.string;

public class Driver21 {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("Hello Java World");

		sb.delete(5, 10);
		System.out.println(sb);
	}
}
