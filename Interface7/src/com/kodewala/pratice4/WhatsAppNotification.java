package com.kodewala.pratice4;

public class WhatsAppNotification implements INotification {

	@Override
	public void sendNotification(String message) {

		System.out.println("WhatsApp notification sent:" + message);
	}

	@Override
	public void getNotificationStatus() {

		System.out.println("WhatApp notification:Sent");
	}

}
