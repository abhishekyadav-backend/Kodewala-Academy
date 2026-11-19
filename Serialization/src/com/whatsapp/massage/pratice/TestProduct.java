package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestProduct {
  
	public static void main(String[] args) {
		
		Product product = new Product();
		product.productId =101;
		product.productName="Laptop";
		product.price = 500500;
	 try {
		 FileOutputStream fos=new FileOutputStream("product.ser");
		 
		 ObjectOutputStream oos=new ObjectOutputStream(fos);
		 oos.writeObject(product);
		 
		 oos.close();
		 fos.close();
		 System.out.println("Product serialization complted Successfully");
	 } catch (IOException e) {
		e.printStackTrace();
	}
}
}