package com.kodewala.pratice;

public class Notification {
	void send() {
		System.out.println("Sending notification");
	}
}

class EmailNotification extends Notification {
	void send() {
		System.out.println("Email notification sent");
	}
}