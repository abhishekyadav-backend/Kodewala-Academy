package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestUser {
 
	public static void main(String[] args) {
		
		User  user = new User();
		user.userId= 102;
		user.userName = "Abhishek";
		user.email ="abhishek@gmail.com";
		user.password = "abc123";
		
		try {
			FileOutputStream fos=new FileOutputStream("User.ser");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			
			oos.writeObject(user);
			oos.close();
			fos.close();
			
			System.out.println("Serialization completed successfully");
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
