package hotel;

public class HotelBooking {

	static double tax = 12;
	int roomNumber;
	int roomCharge;
	String customerName;
	int day;
	String city;
	
	HotelBooking(int _roomNumber,int _roomCharge,String _customberName,int _day,String _city){
		
		this.roomNumber = _roomNumber;
		this.roomCharge = _roomCharge;
		this.customerName = customerName;
		this.day = _day;
		this.city = _city;
	}
	  
	
	public void Booking() {
		
		double total = roomCharge * day;
        double taxAmount = total * tax / 100;
        double finalAmount = total + taxAmount;

        System.out.println("Customer: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("City: " + city);
        System.out.println("Room Charge Per Day: " + roomCharge);
        System.out.println("Days: " + day);
        System.out.println("Total: " + total);
        System.out.println("Tax: " + taxAmount);
        System.out.println("Final Amount: " + finalAmount);
        System.out.println("----------------------");
    }
}

