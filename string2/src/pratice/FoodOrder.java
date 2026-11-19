package pratice;

import java.util.Scanner;

public class FoodOrder {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter  Foodname");
		String foodname = scanner.nextLine();

		if (foodname.equals("pizza")) {
			System.out.println("Pizza Ordered:");
		}
		
		else {
			System.out.println("Differnt Food Order:");
		}
		scanner.close();
	}
}
