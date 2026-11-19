package mobile;

public class User {

	public static void main(String[]args) {
		
		Mobile m1 = new Mobile();
		System.out.println(m1.brand+""+ m1.price+""+m1.storage+""+m1.color);
		
		Mobile m2 = new Mobile("Realme",15000);
		System.out.println(m2.brand+""+m2.price);
		
		Mobile m3 = new Mobile("iphone", 15000, 256,"Black");
		System.out.println(m3.brand +""+m3.price+""+m3.storage+""+m3.color);
	}
		
	}

