package com.abstraction.praticce;

public class AcRemote extends Remote {

	@Override
	public void powerOn() {

		System.out.println("Ac is ON");
	}

	@Override
	public void changeChannel() {
		System.out.println("Ac has no channels, mode changed");
	}

	public static void main(String[] args) {

		Remote[] remotes = { new TvRemote(), new AcRemote() };

		for (Remote r : remotes) {
			r.powerOn();
			r.changeChannel();
		}
	}

}
