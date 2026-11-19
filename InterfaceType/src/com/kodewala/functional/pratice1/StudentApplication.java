package com.kodewala.functional.pratice1;

public class StudentApplication {
	public static void main(String[] args) {

		IResultChecker resultChecker = (  int marks) -> {
			if (marks >= 40) {
				return"PASS";
			} else {
				return"FAIL";
			}
		};
		System.out.println("Marks:75,result" + resultChecker.checkResult(75));
		System.out.println("Marks:35,result:" + resultChecker.checkResult(35));
        System.out.println("Marks:40,result:"+resultChecker.checkResult(40));
	}
}
