package com.kodewala.ploymorphism;

 class NetBankingPayment extends Payment 
{
	@Override
	public void doPayment() 
	{
		System.out.println("NetBankingPayment.doPayment()....... NetBankingPayment ");
	}
}
