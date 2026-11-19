package com.kodewala.exception.pratice1;

public class OrderService {

	public void processOrder(Customer customer, int amount, int quantity) {

		System.out.println("Order processing started");

		try {
			try {
				if (customer == null) {
					throw new NullPointerException("Customer is null");
				}
				if (customer.email == null) {
					throw new NullPointerException("Customer email is missing");
				}
				System.out.println("Customer validation successful");
				System.out.println("Customer Name:" + customer.customerName);
			} 
			catch (NullPointerException e) 
			{
				System.out.println("Customer validation failed:" + e.getMessage());
			}
			try {
				int payment = amount / quantity;

				System.out.println("Payment calculation successful");
				System.out.println("Payment Amount:" + payment);
			}
			catch (ArithmeticException e) 
			{
				System.out.println("Payment calculate failed:" + e.getMessage());
			}
			System.out.println("Order processing continues");
		}
		catch (Exception e) 
		{
			System.out.println("Unexpected order processing error" + e.getMessage());
		} 
		finally 
		{
			System.out.println("Order processing completed");
		}
	}
}
