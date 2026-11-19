package pratice;

import java.util.Scanner;

public class PasswordCheck {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a username:");
		String username= sc.nextLine();
		
		System.out.println("Enter a password");
		String password = sc.nextLine();
		
		if (username.equals("Abhi") && password.equals("java123")) {
			System.out.println("Login successful ");
		}else if (!username.equals("Abhi")) {
			System.out.println("Invalid Username");
		}else {
			System.out.println("Invalid password");
		}
		sc.close();
	}
}
