package com.whatsapp.massage.pratice;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Account implements Serializable {
   
	private static final long serialVersionUID = 1L;
	int accountNumber;
	String accountHolder;
	double balance;
	
	private void writeObject(ObjectOutputStream oos)throws IOException{
		oos.defaultWriteObject();
		System.out.println("Custom serialization execution");
	}
}
