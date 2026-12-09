package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class UPISystem {

	public static void main(String[] args) {

		LinkedHashSet<Integer> upi = new LinkedHashSet<Integer>();
         System.out.println("Merchant IDs:");
		upi.add(501);
		upi.add(503);
		upi.add(502);
		upi.add(501);
		upi.add(504);
		upi.add(503);
		upi.add(505);

		System.out.println("is Marchent 504 Avaliable:" + upi.contains(504));

		upi.remove(502);
		upi.add(502);

		System.out.println("Total UniquePayments2 Merchent:"+upi.size());
		System.out.println(upi);
	}
}
