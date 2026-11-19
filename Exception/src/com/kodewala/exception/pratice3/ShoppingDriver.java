package com.kodewala.exception.pratice3;

public class ShoppingDriver {

	public static void main(String[] args) {
     
		ShoppingService service = new ShoppingService();
		
		int amount = -1000;
		int discount = 10;
		
		try {
			int result = service.calculateDiscount(amount,discount);
			
			System.out.println("product amount:"+amount);
			System.out.println("Discount:"+discount);
			System.out.println("Final Amount:"+result);
		}catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("Discount calculation completed");
		}
	}
}
