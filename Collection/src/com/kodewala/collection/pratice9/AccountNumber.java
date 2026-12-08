package com.kodewala.collection.pratice9;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class AccountNumber {

	public static void main(String[] args) {
		TreeSet<Integer> accounts = new TreeSet<Integer>();

		accounts.add(7005);
		accounts.add(3002);
		accounts.add(9001);
		accounts.add(1004);
		accounts.add(5003);
		accounts.add(3002);

		for (Integer id : accounts) {
			System.out.println(id);
		}
		System.out.println("First Account:" + accounts.first());
		System.out.println("Last Account:" + accounts.last());
		
		System.out.println("Account 5003 exits:"+accounts.contains(5003));
	}
}
