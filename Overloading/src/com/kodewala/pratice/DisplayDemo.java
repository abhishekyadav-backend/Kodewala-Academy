package com.kodewala.pratice;

public class DisplayDemo {
	void display(int number) {
		System.out.println("Integer value:" + number);
	}

	void dispay(String text) {
		System.out.println("String value:" + text);
	}

	public static void main(String[] args) {
		DisplayDemo demo = new DisplayDemo();
		
		demo.display(100);
		demo.dispay("Hello java");
	}
}
