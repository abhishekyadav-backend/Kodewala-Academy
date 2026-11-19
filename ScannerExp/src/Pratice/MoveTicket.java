package Pratice;

import java.util.Scanner;

public class MoveTicket {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Customer name");
		String Customername = sc.nextLine();

		System.out.println("Enter a number of ticket");
		int numberOfTicket = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter a price per ticket");
		int price = sc.nextInt();
		sc.nextLine();
		//System.out.println("Total price");
		//int total = sc.nextInt();
		//sc.nextLine();
		int Total = numberOfTicket * price;

		System.out.println("Customername :" + Customername);
		System.out.println("numberOfTicket :" + numberOfTicket);
		System.out.println("price :" + price);
		System.out.println("total :" + Total);
	}
}
