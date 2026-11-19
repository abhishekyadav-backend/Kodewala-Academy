package com.kodewala.pratice;

public class NotificationSystem {
 public static void main(String[] args) {
	 Notification n1 = new EmailNotification();
	 n1.send();
	 Notification n2 = new SMSNotification();
	 n2.send();
}
}
