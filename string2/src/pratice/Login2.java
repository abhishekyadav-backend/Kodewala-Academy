package pratice;

import java.util.Scanner;

public class Login2 {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter username:");
		String username = scanner.nextLine();

		System.out.println("Enter password:");
		String password = scanner.nextLine();

		if (username.equals("abhi") && password.equals("java123"))
		{
			System.out.println("Login successful");
		}
		else if (!username.equals("abhi")) 
		{
			System.out.println("Invalide username");
		} 
	//else 
		
	//	{
		//	System.out.println("Invalide password");
		//}
		scanner.close();
	}
}