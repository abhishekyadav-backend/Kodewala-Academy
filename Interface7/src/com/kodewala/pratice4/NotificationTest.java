package com.kodewala.pratice4;

public class NotificationTest {
	public static void main(String[] args) {

		EmailNotification e1 = new EmailNotification();
		e1.sendNotification("Welcome User");
		e1.getNotificationStatus();

		System.out.println("------------------");

		SMSNotification n1 = new SMSNotification();
		n1.sendNotification("your otp 123");
		n1.getNotificationStatus();
		System.out.println("--------------------");

		WhatsAppNotification w1 = new WhatsAppNotification();
		w1.sendNotification("Your order is confirmed");
		w1.getNotificationStatus();
	}
}
