package practice;

public class FilghtDiscount {

	public int calculateDiscount(int fare) {
		int discount = 0;
		
		if (fare < 3000) {
           discount = 0;
           System.out.println("No discount");
		}
		else if (fare>3000 && fare<=7000) {
			discount = (fare*10)/100;
			System.out.println("Discount is 10% of fare which is "+discount);
		} else if (fare>7000) {
			discount = (fare*10)/100;
			System.out.println("Discount is 15% of fare which is "+discount);
		}
		if (discount >1000){
			discount = 1000;
		}
		return discount;
	}
}
