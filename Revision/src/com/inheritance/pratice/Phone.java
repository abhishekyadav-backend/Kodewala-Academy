package com.inheritance.pratice;

public class Phone {

	private String brand;

	public Phone(String brand) {
		super();
		this.brand = brand;
	}
  public void  call() {
	  System.out.println("Calling.....");
  } 
  public void displayDeatils() {
	  System.out.println("Band:"+brand);
  }
}
