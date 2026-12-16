package com.kodewala.collection.pratice12;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class BankinkingNotification {

	public static void main(String[] args) {

		CopyOnWriteArrayList<String> notifications = new CopyOnWriteArrayList<>();

		notifications.add("Payment Successful");
		notifications.add("UPI Transaction Completed");
		notifications.add("Account Debited");

		Iterator<String> itr = notifications.iterator();

		System.out.println("Iterator Output");

		while (itr.hasNext()) {

			String notification = itr.next();
			System.out.println(notification);

			if (notification.equals("UPI Transaction Complted")) {
				notifications.add("New Transction Alert");
			}
		}
		System.out.println("Update List:");
		for (String notification : notifications) {
			System.out.println(notification );
		}
	}

}
