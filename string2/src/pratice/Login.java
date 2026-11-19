package pratice;

import java.util.Scanner;

public class Login {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a username");
		String username = scanner.nextLine();

		if (username == "abhi") {
			System.out.println("Login Successful using ==");
		}else {
			System.out.println("Invalide username");
		}if (username .equals("abhi")) {
			System.out.println("Login Successful equal()");
		}else {
			System.out.println("Invalide username");
		}
		scanner.close();
	}
}
