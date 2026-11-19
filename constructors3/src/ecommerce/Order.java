package ecommerce;

public class Order {
	static double gst = 20;
	static double deliveryCharge = 30;
	int amount;
	String productName;
	int customberId;
	String customberName;
	String deliveryAddress;

	Order(int _amount, String _productName, int _customberId, String _customberName, String _deliveryAddress) {

		this.amount = _amount;
		this.productName = _productName;
		this.customberId = _customberId;
		this.customberName = _customberName;
		this.deliveryAddress = _deliveryAddress;
	}
}
