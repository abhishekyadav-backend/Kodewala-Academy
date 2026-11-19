package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestPayment {
    
	public static void main(String[] args) {
		
		Payment payment  = new Payment();
		
		payment.paymentId = 101;
		payment.paymentMode = "Credit Card";
		payment.amount = 50000;
		
		try {
			FileOutputStream fos=new FileOutputStream("Payment.ser");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			
			oos.writeObject(payment);
			oos.close();
			fos.close();
			System.out.println("Payment serialization complted successfully");
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
