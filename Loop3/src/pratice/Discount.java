package pratice;

import java.util.Scanner;

public class Discount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int discount = sc.nextInt();
		sc.nextLine();
			
			System.out.println("Enter a custimer type 1 Gold ,2 Silver , 3 Regular");
			String type = sc.nextLine();
			Ecomarce ec = new Ecomarce();
			ec.discount(type,discount);
			sc.close();
	}

}
