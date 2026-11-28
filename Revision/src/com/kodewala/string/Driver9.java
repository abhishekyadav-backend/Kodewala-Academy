package com.kodewala.string;

public class Driver9 {
   
	public static void main(String[] args) {
		
		StringBuffer sb = new StringBuffer("Abhishek");
		sb.append("Kumar");
		
		System.out.println("Update Name:"+sb);
		System.out.println("Length:"+sb.length());
		System.out.println("Cpacity:"+sb.capacity());
	}
}
