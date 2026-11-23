package com.kodewala.exception.pratice4;

public class ProductService {

	public void calculateTotal(Product product) {
		try {
			if (product.price < 0 || product.quantity < 0) {
				throw new IllegalArgumentException("Invalid product details");
			}
			double totalprice = product.price * product.quantity;
			System.out.println("Product Price:" + product.price);
			System.out.println("Quantity:" + product.quantity);
			System.out.println("Total Price:" + totalprice);
		} catch (IllegalArgumentException e) {
			System.out.println("Calculate Failed:" + e.getMessage());
		}

	}

	public static void main(String[] args) {
		Product product = new Product();

		product.price = 500;
		product.quantity = 4;

		ProductService service = new ProductService();
		service.calculateTotal(product);
	}
}
