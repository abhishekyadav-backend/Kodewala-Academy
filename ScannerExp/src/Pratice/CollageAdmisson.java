package Pratice;

import java.util.Scanner;

public class CollageAdmisson {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Studentname");
		String Studentname = sc.nextLine();
		
       System.out.println("Age");
       int age = sc.nextInt();
       sc.nextLine();
       
       System.out.println("Course");
       String course = sc.nextLine();
       
       System.out.println("Fees");
       int fees = sc.nextInt();
       sc.nextLine();
       
       System.out.println("Address");
       String Address = sc.nextLine();
       
       System.out.println("Studentname :"+Studentname);
       System.out.println("Age :"+age);
       System.out.println("Course"+course);
       System.out.println("Studentname"+fees);
       System.out.println("Studentname"+Address);
    }

}
