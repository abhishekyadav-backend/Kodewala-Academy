package com.abstraction.praticce;

public class TvRemote extends Remote {

	@Override
	public void powerOn() {
		System.out.println("Tv is ON");

	}

	@Override
	public void changeChannel() {
		System.out.println("TV channel chnaged");

	}

}
