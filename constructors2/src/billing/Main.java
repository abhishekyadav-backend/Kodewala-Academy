package billing;
import store1.Product;
public class Main {

	public static void main(String[] args) {

		Product p = new Product("Laptop",2000.0,2);

		System.out.println("Product Name: " + p.name);
		System.out.println("Price: " + p.price);
		System.out.println("Quantity: " + p.quantity);
		System.out.println("Total Bill: " + p.getTotalPrice());
	}
}
