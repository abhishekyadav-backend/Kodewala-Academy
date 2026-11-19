package Day_3;

public class Invoice extends Object {

	static int gst = 18 ;
	int amount;
	String itemName;
	String billingAddress;
	String customerId;
	String customerName;
	
	Invoice (int _amount, String _itemName,String _billingAdress, String _customerId, String _customerName)
	{
		 
		
		this.amount = _amount;
		this.itemName = _itemName;
		this.billingAddress = _billingAdress;
		this.customerId = _customerId;
		this.customerName = _customerName;
		
	} 

}

