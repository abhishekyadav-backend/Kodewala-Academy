package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Test2product {

	public static void main(String[] args) {

		Product product = new Product();
		
		product.productId = 101;
		product.productName = "Laptop";
		product.price = 555000;
		
		try {
			FileOutputStream  fos=new FileOutputStream("Product.ser");
			
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.close();
			fos.close();
			System.out.println("Product serialization completed successfully");
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
