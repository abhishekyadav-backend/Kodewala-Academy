package com.amazon.sample;

import java.util.Scanner;

public class HelloWorld {
      public static void main(String[]args) {
    	  System.out.println("HelloWorld ! from Eclipse ID");
    	  int amount = 200;
    	  System.out.println("Amount : "+amount);
    	  HelloWorld.doSomething();
      }
      public static void doSomething() {
    	  System.out.println("HelloWorld.doSomething()");
      }
}
