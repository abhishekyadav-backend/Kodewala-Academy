package com.kodewala.exception.pratice4;

public class CartService {

	public void  calculateAverage(ShoppingCart cart) {
		
		try {
			
			if (cart.productCount == 0) {
				throw new ArithmeticException("Product count cannot be zero");
			} 
			double averagePrice = cart.totalAmount / cart.productCount;
			
			System.out.println("Total Amount:"+cart.totalAmount);
			System.out.println("Product Count:"+cart.productCount);
			System.out.println("Average price:"+averagePrice);
			
			
		} catch (ArithmeticException e) {
			System.out.println("Calculate Failed:"+e.getMessage());
		}
		
	}
	public static void main(String[] args) {
		ShoppingCart cart  = new ShoppingCart();
		
		cart.totalAmount = 3000;
		cart.productCount= 3;
		
		CartService service = new CartService();
		service.calculateAverage(cart);
	}
}
