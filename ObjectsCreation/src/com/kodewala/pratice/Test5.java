package com.kodewala.pratice;

public class Test5 {
  static int x =1;
  static {
	  x+=2;
  }
  static {
	  x*=3;
  }
  static {
	  x-=2;
  }
  public static void main(String[] args) {
	System.out.println(x);
}
}
