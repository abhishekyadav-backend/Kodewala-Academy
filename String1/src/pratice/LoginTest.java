package pratice;

import java.util.Scanner;

public class LoginTest {
public static void main(String[] args) {
	Scanner  sc = new Scanner(System.in);
	
	System.out.println("Enter username:");
	String username = sc.nextLine();
	
	String correctUser ="Abhi";
	System.out.println(username==correctUser); // false
	System.out.println(username.equals(correctUser));
	sc.close();
}
}
