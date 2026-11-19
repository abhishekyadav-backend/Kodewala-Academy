package com.kodewala.pratice;

public class Test2 {
   static int x = 2;
   
   static {
	   x*=3;
	   System.out.println(x);
   }
   static {
	   x+=4;
	   System.out.println(x);
   }
   public static void main(String[]atgs) {
	   System.out.println(x);
   }
}
