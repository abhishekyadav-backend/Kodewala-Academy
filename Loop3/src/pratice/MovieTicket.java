package pratice;

public class MovieTicket {

	public static void main(String[] args) {
		String ticketType = args[0];
		int amount = Integer.parseInt(args[1]);
		MovieTicket movie = new MovieTicket();
		double discount = movie.calculateDiscount(ticketType,amount);
		
		System.out.println("Amount :"+amount);
		System.out.println("Ticket Type :"+ticketType);
		System.out.println("Discount :"+discount);
		System.out.println("Amount after discount :"+(amount -discount));

	}
	double calculateDiscount(String ticketType, int amount) {
	double discount = 0;
	
		switch(ticketType) {
		case"Premium":
			discount = amount*20.0/100;
			break;
		case"Gold":
			discount = amount*15.0/100;
			break;
		case "Silver":
			discount = amount*10.0/100;
			break;
			
			default :
				System.out.println("pleas enter a valid  ticket type ");
		}
		if (discount>500) {
			discount =500;
		}
		return discount;
	}
}
