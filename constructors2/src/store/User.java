package store;

public class User {

	
	    public static void main(String[] args) {

	        Product b1 = new Product("Iphone", 150000, "Btm_layout", 50);
	        System.out.println(b1.productName + " " + b1.price + " " + b1.description + " " + b1.quantity);

	        Product b2 = new Product("Realme", "Btm_layout");
	        System.out.println(b2.productName + " " + b2.description);

	        Product b3 = new Product();
	        System.out.println(b3.productName+""+b3.description);
	        
	    }
	
}
