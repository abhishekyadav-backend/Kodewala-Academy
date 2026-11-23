package com.kodewala.exception.pratice4;

public class ProductController {
   
	public static void main(String[] args) {
		
		ProductService2 service = new ProductService2();
		
		int productId = 101;
		try {
			service.findProductById(productId);
			
		}
		catch (ProductNotFoundException e) 
		{
			System.out.println("product Search Faild:"+e.getMessage());
		}
	}
}
