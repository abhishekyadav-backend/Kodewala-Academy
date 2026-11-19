package hotel;

public class Main {
	public static void main(String[] args) {

        HotelBooking h1 = new HotelBooking(3000, 101, "Abhishek", 3, "Bangalore");

        HotelBooking h2 = new HotelBooking(2000, 202, "Rahul", 2, "Patna");

        h1.Booking();
        h2.Booking();
	}
}
