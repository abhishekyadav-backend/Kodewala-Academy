package practice;

public class Movie {
	public int calculatePrice(int age) {
		int price =0;

		if (age < 5) {
			price = 0;
			System.out.println("Ticket is Free");

		} else if (age >= 5 && age <= 12) {
			price = 100;
			System.out.println("Child Ticket");

		} else if (age >= 13 && age <= 59) {
			price = 200;
			System.out.println("Adult Ticket");

		} else if (age >= 60) {
			price = 120;
			System.out.println("Senior Citizen Ticket");
		}

		return price;
	}
}