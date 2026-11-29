package com.kodewala.string;

public class Driver17 {

	public static void main(String[] args) {

		StringBuilder sb = new StringBuilder("Transaction:");

		int amount = 5000;
		double balance =   12500.0;
		boolean status = true;
		sb.append( amount);
		sb.append(" ");
		sb.append( balance);
		sb.append(" ");
		sb.append(status);
		System.out.println(sb);
	}
}
