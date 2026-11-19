package com.kodewala.pratice;

public class Test4 {
	static int x = 10;
     static {
    	 System.out.println("A:"+x);
    	          x=20;
     }
     static {
    	 System.out.println("B:"+x);
     }
     public static void main(String[] args) {
		System.out.println("c"+x);
	}
}
