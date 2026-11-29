package com.kodewala.string;

public class Driver13 {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Employee: Abhishek, Role: Developer");

		int start = sb.indexOf("Developer");
		int end = start + "Developer".length();
		sb.replace(start, end, "Java  Backend Developer");

		int index = sb.indexOf("Java");
		sb.insert(index, "Senior");
		sb.append(", Department: IT");
		sb.delete(0, "Employee:".length());
		sb.reverse();

		System.out.println(sb);
	}
}