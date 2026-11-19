package store;

public class Product {
	public String productName;
    public int price;
    public String description;
    public int quantity;

    Product(String _productName, int _price, String _description, int _quantity) {
        this.productName = _productName;
        this.price = _price;
        this.description = _description;
        this.quantity = _quantity;
    }

     Product(String _productName, String _description) {
        this.productName = _productName;
        this.description = _description;
    }

     Product() {
    }
}
