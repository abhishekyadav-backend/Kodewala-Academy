package com.kodewala.collection.pratice1;

import java.sql.Time;
import java.util.Scanner;

public class StudentResult {
  
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int [] marks = new int [5];
		int totalMarks = 0;
		System.out.println("Enter marks of 5 subjeccts:");
		
		for(int i = 0; i<marks.length;i++) {
			
			System.out.println("Enter marks for subject subject "+(i+1));
			
			marks [i] = scanner.nextInt();
			totalMarks = totalMarks+marks[i];
		} 
		double avaerage =  totalMarks/5.0;
		
		System.out.println("\n Student Result:");
		
		for(int i =0;i<marks.length;i++) {
		
			System.out.println("subject"+(i+1)+":"+marks[i]);
		} 
		System.out.println("Total Mrks:"+totalMarks);
		System.out.println("Average Marks:"+avaerage);
		
		boolean ispass = true;
		
		for(int i = 0; i<marks.length;i++) {
			if (marks[i]>35) {
				ispass = false;
				break;
			}
		} 
		if (ispass) {
			System.out.println("Result:Pass");
		}else {
			System.out.println("Result:FAIL");
		} 
		scanner.close();
	}
}
