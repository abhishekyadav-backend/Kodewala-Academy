package com.kodewala.exception.pratice2;

public class TransferController {

	public static void main(String[] args) {

		TransferService s1 = new TransferService();

		String senderAcc = "SBI_37568796";
		String receiverAcc = "HDFC_86576587867";
		int amount = -50000;

		try {
			s1.transferMoney(senderAcc, receiverAcc, amount);
		} catch (NullPointerException e) {
			System.out.println("Account Error: " + e.getMessage());

		} catch (IllegalArgumentException e) {
			System.out.println("Transaction Error:"+e.getMessage());
		}
		catch (Exception e) {
			System.out.println("Something went wrong");
			//e.printStackTrace();
		} finally {
			System.out.println("Transaction process complted");
		}
	}
}
