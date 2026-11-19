package practice;

public class ShoppingDiscount {
	public int calculateDiscount(int amount) {
	 int discount =0;
	 if (amount<2000) {
		 System.out.println("No discount");
	 }else if (amount>=200 && amount<=5000) {
		 discount = (amount*10)/100;
		 System.out.println(discount);
	 }else if (amount>5000 && amount<=10000) {
		 discount = (amount*15)/100;
	 }else {
		 discount = (amount*20)/100;
		 System.out.println(discount);
	 }
	 if (discount>2000) {
		 discount = 2000;
	 }
	  return discount;
 }
}
