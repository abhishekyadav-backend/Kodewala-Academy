package pratice;

public class Ecomarce {

	public static void main(String[] args) {
		String customerType =args[0];
		String category = args [1];
		
		double price = Double.parseDouble(args[2]);
		int quantity = Integer.parseInt(args[3]);
		
		double discountRate = 0;
		switch(customerType) {
		case "Premium":
			discountRate = 20; 
			break;
		case"Gold":
			discountRate =15;
			break;
		case"Regular":
			discountRate = 5;
			break;
			
			default :
				System.out.println("Invalid Customer Type");
				return;
		}
		double total = price * quantity;
		double discount = total*discountRate/100;
		double finalAmount = total-discount;
		
		System.out.println("Customer Type :"+customerType);
		System.out.println("Cateogary :"+category);
		System.out.println("Total Amount : " + total);
		System.out.println("Discount : " + discount);
		System.out.println("Final Amount : " + finalAmount);
		
		
	}

	public void discount(String type, int discount) {
		// TODO Auto-generated method stub
		
	}

}
