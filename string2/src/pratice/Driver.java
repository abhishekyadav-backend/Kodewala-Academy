package pratice;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a userName");
		
		String username = sc.nextLine();
		if (username == "abhi") {
			System.out.println("Login Successful using ==");
		} else {
			System.out.println("Invalid username using ==");
		}
		if (username.equals("abhi")) {
			System.out.println("Logine Successful equals ()");
		} else {
			System.out.println("invalid username using equals()");
		}
		sc.close();
	}

}
