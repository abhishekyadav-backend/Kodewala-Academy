package com.whatsapp.massage.pratice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestOrder {
    
	public static void main(String[] args) {
		 
		// Create Address object 
		Address  address = new Address();
		address.city = "Banglore";
		address.state = "Karnataka";
		
		// Create Customer object
		Customer customer = new Customer();
		customer.customerId = 101;
		customer.customerName = "Abhishek";
		customer.address = address;
		
		// Create  order object
		
		Order order = new Order ();
		
		order.orderId = 1011;
		order.amount = 5500000;
		order.customer = customer;
		
		try {
			FileOutputStream  fos=new FileOutputStream("Order.ser");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			
			oos.close();
			fos.close();
			
			System.out.println("Order objecct graph serialization successfully");
			
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
