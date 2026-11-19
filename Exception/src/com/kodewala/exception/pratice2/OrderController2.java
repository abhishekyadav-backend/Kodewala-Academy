package com.kodewala.exception.pratice2;

public class OrderController2 {
  
	public static void main(String[] args) {
		 
		OrderService service = new OrderService();
		
		try {
			service.placeOrder(0);
		}
		catch (IllegalArgumentException e) {
			System.out.println("Error:"+e.getMessage());
		} 
		finally {
			System.out.println("Order processing completed");
		}
	}
}
