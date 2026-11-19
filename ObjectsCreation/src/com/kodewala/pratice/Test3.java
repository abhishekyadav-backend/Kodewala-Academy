package com.kodewala.pratice;

public class Test3 {
  static  int x = 5;
  static int  y = 10;
  
  static {
	  x+=y;
	  y+=x;
  }
  public static void main(String[] args) {
	System.out.println(x);
	System.out.println(y);
}
}
