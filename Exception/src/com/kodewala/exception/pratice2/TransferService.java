package com.kodewala.exception.pratice2;

public class TransferService {

	public void transferMoney(String senderAcc, String receiverAcc, int amount) {
		System.out.println("Money transfer started");

		if (senderAcc == null) {
			throw new NullPointerException("Sender account cannot be null");
		}
		if (receiverAcc == null) {
			throw new NullPointerException("Receiver account cannot be null");
		}
		if (amount <= 0) {
			throw new IllegalArgumentException("Invalid transfer amount");
		}
		System.out.println("Money transfer successfully:");
		System.out.println("Sender Account :" + senderAcc);
		System.out.println("Reciver Account :" + receiverAcc);
		System.out.println("Trnasfer Amount:" + amount);
	}
}
