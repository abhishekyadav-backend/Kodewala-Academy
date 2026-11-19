package pratice;

import java.util.Scanner;

public class StudentNameComparison {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first student name :");
		String name1 = sc.nextLine();
		
		System.out.println("Enter second student  name :");
		String name2 = sc.nextLine();
		
		System.out.println("Using == : " + (name1 == name2));

        System.out.println("Using equals() : " + name1.equals(name2));
        sc.close();
	}

}
