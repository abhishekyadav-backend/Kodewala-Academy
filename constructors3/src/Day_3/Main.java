package Day_3;

public class Main {
	public static void main(String[] args) {
		
	
	Invoice inv1 = new Invoice(1800, "iphone","btm","2001","Amit");
	Invoice inv2 = new Invoice(100, "phone","bymtlayout","2002","Ajay");
	
	
    System.out.println(inv1.amount+" "+inv1.billingAddress+"  "+inv1.customerId+" "+inv1.customerName+"  "+inv1.gst);
    System.out.println(inv2.amount+" "+inv2.itemName+"  "+inv2.billingAddress+" "+inv2.customerId+" "+inv2.customerName +""+inv2.gst);
	}
}
