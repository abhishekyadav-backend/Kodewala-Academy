package com.whatsapp.massage.pratice;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javax.swing.colorchooser.AbstractColorChooserPanel;

public class DriverDeserialization {

	public static void main(String[] args) throws ClassNotFoundException {

		try (FileInputStream fis = new FileInputStream("transaction.ser");
				ObjectInputStream oos = new ObjectInputStream(fis)) {
                   
			Transaction transaction = (Transaction) oos.readObject();
			//oos.writeObject(transaction);
			
			System.out.println("Transcation ID:" + transaction.getTransactionId());
			System.out.println("Account Holder:" + transaction.getAccountHolder());
			System.out.println("Amount:" + transaction.getamount());
			System.out.println("PIN:" + transaction.getpin());
			System.out.println("Bank Name:"+Transaction.getBankname());

		} catch (IOException  |ClassNotFoundException e) {
              e.printStackTrace();
		}
	}
}
