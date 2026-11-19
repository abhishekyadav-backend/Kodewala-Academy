package com.whatsapp.massage;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Driver {
	public static void main(String[] args) throws IOException, ClassNotFoundException {

		FileInputStream fis = new FileInputStream("F:\\KodeWala Program\\August\\WorkSpace\\Serialization\\message.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);

		Message message = (Message) ois.readObject();
		
		System.out.println("De Se :"+message.getMessageId()+"and user id"+message.getUserId());
	}
}
