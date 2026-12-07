package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

import javax.security.auth.login.AccountException;

public class UniqueAccounts {

	public static void main(String[] args) {

		LinkedHashSet<Long> acc = new LinkedHashSet<>();

		acc.add(100001L);
		acc.add(100002L);
		acc.add(100003L);
		acc.add(100001L);
		acc.add(100004L);
		acc.add(100002L);
		acc.add(100005L);

		System.out.println("Account exists:" + acc.contains(100003L));

		acc.remove(100002L);
		System.out.println("Total account:" + acc.size());

		for (Long id : acc) {
			System.out.println(id);
		}
	}
}
