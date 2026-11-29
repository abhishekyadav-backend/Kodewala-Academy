package com.kodewala.string;

public class Driver22 {

	public static void main(String[] args) {

		StringBuilder sb = new StringBuilder("Transaction ID: TXN101");

		sb.append("|Amount:5000");

		sb.append("|Status: SUCCESS");
		sb.insert(0, "HDFC ");

		int start = sb.indexOf("SUCCESS");
		int end = start + "SUCCESS".length();

		sb.replace(start, end, "COMPLETED");
		System.out.println(sb);

		System.out.println("Length:" + sb.length());

		System.out.println("Capcity:" + sb.capacity());

		sb.reverse();
		System.out.println("Reversed:" + sb);

		sb.reverse();

		System.out.println("Original:" + sb);

	}
}
