package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class DriverSerialization {

	public static void main(String[] args) {
		
		Transaction transaction = new Transaction("TXN101","Abhishek",25000.0, "123");
		
		try  (FileOutputStream fos= new FileOutputStream("transaction.ser");
				
				ObjectOutputStream  oos=new ObjectOutputStream(fos)){ 
				
			
			oos.writeObject(transaction);
			System.out.println("Transaction Serialized Successfully");
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
