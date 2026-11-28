package com.kodewala.string;

public class Driver11 {
   
	public static void main(String[] args) {
		
		StringBuffer sb=new StringBuffer("HelloWorld");
		
		sb.delete(5, 10);
		System.out.println(sb);
		
		sb.deleteCharAt(1);
		System.out.println(sb);
	}
}
