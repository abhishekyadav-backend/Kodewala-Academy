package ecommerce;

public class Main {
	public static void main(String[] args) {

		Order o1 = new Order(5000, "Lapttop", 101, "Abhishek", "Bihar");
		Order o2 = new Order(20000, "Mobile", 102, "Avi", "Patna");

		System.out.println("Amount: " + o1.amount + "  " + o1.productName + "  " + o1.customberId + "  "
				+ o1.customberName + "  " + o1.deliveryAddress);
		System.out.println(o2.amount + "  " + o2.productName + " " + o2.customberId + "  " + o2.customberName + "  "
				+ o2.deliveryAddress);
	}
}
