package com.whatsapp.massage;

import java.io.IOException;

public class Driver {
	public static void main(String[] args) throws IOException {
		MessageSerialization messageSerialization = new MessageSerialization();

		Message message = new Message("MSG1","kya kar rahi ho","User123");

		messageSerialization.serializeMsg(message);
	}
}
