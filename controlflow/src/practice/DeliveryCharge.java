package practice;

public class DeliveryCharge {
	public int calculateCharge(int distance) {
		int charge = 0;
		if (distance <= 3) {
          charge = 20;
          System.out.println(charge);
		}else if (distance>=4 && distance<=7) {
			charge = 40;
			System.out.println(charge);
		}else if (distance>=8 && distance<=12) {
			charge = 70;
			System.out.println(charge);
		}else if (distance>12) {
			charge = 100;
			System.out.println(charge);
		}
		return  charge;
	}
}
