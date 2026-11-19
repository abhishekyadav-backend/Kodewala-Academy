package pratice;

public class HostelBooking {

	public static void main(String[] args) {

		String roomType = args[0];
		int amount = Integer.parseInt(args[1]);
		HostelBooking hotel = new HostelBooking();
		double discount = hotel.calculateDiscount(roomType, amount);

		System.out.println("Amount :" + amount);
		System.out.println("Room Type :" + roomType);
		System.out.println("Discount : " + discount);
		System.out.println("Amount after discount :" + (amount - discount));

	}

	double calculateDiscount(String roomType,int amount) {
		double discount =0;
		if (amount>3000) {
			switch(roomType) {
			case"Deluxe":
				discount = amount*20.0/100;
				break;
			case"Premium":
				discount = amount*30.0/100;
				break;
			case"Normal":
				discount = amount*10.0/100;
				
				default:
					System.out.println("Please Enter a valid Room Type");
			}
		} 
		return discount;
	}

}
