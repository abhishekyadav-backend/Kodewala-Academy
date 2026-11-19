package mobile;

public class Mobile {
	public String brand;
	public int price;
	public int storage;
	public String color;

	// Constructor1
	Mobile() {

	}

	Mobile(String brand, int price) {
		this.brand = brand;
		this.price = price;
	}

	Mobile(String brand, int price, int storage, String color) {
		this.brand = brand;
		this.price = price;
		this.storage = storage;
		this.color = color;
	}
}
