package com.kodewala.string;

public class Driver10 {

	public static void main(String[] args) {

		StringBuffer sb = new StringBuffer("JavaDeveloper");
		sb.insert(4, "Backend");

		System.out.println("Update value:" + sb);
		sb.replace(12, 21, "Engineer");
		System.out.println(sb);
	}
}
