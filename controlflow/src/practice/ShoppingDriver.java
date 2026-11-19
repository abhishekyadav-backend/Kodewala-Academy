package practice;

public class ShoppingDriver {
	public static void main(String[] args) {
		ShoppingDiscount dis = new ShoppingDiscount();
		int  tot = dis.calculateDiscount(8000);
		System.out.println(tot);
	}
}
