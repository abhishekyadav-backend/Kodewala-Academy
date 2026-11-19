package Pratice;

import java.util.Scanner;

public class OnlineShoping {
	//private static String customerName;

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
	     System.out.println("Enter a customerName");
	     String Customername = sc.nextLine();
	     
	     System.out.println("productname");
	     String  productname  = sc. nextLine();
	     
	     System.out.println("Enter a price");
	     int price = sc.nextInt();
	     sc.nextLine();
	     
	     System.out.println("Enter a Quantity");
	     int Quantity = sc.nextInt();
	     sc.nextLine();
	     
	     System.out.println("Enter a address");
	     String address = sc.nextLine();
	     
	     System.out.println("CustomerName :"+ Customername );
	     System.out.println("Productname  :"+ productname);
	     System.out.println("price :"+price);
	     System.out.println("Quantity : "+Quantity);
	}
}
