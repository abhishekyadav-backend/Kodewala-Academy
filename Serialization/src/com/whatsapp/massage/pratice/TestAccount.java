package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestAccount {
   
	public static void main(String[] args) {
		
		Account account = new Account();
		account.accountNumber  = 101;
		account.accountHolder = "Abhishek";
		account.balance = 500000;
		
		try {
			FileOutputStream fos=new FileOutputStream("account.ser");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			oos.writeObject(account);
			
			oos.close();
			fos.close();
			System.out.println("Account serialization completed successfully");
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
