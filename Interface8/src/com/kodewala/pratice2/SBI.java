package com.kodewala.pratice2;

public class SBI  implements IBank{

	@Override
	public void withdraw(int amount) {
		System.out.println("Withdrawal:"+amount);
		
	}

}
