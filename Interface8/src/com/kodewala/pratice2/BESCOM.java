package com.kodewala.pratice2;

public class BESCOM implements IElectricity {

	@Override
	public void calculateBill(int units) {
		System.out.println("Units:"+units);
		int bill = units*5;
		System.out.println("your total bill:"+bill);
		
	}

}
