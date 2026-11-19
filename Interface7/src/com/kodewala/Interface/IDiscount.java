package com.kodewala.Interface;
   // java version 1.7 or before
public interface IDiscount {
   // public abstract int calculateDiscount
	public abstract int calculateDiscount(int amount,int rate);
	
	public abstract void calculateDiscountTax(int tax);
}
