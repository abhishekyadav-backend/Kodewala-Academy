package com.kodewala.pratice;

public class Notification {
 void send() {
	 System.out.println("Sending notification through Email");
 }
}
class EmailNotification extends Notification{
	@Override
	void send() {
		System.out.println("Sending notification through Email");
	}
}
class SMSNotification extends Notification{ 
	@Override
	void send() {
		System.out.println("Sending notification through SMS");
	}
}