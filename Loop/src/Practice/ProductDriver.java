package Practice;

public class ProductDriver {
	public static void main(String[] args) {
      
		Product user1 = new Product("Iphone",18000,"Electronics");
		Product user2 = new Product("Iphone ultrapro",98000,"Electronics");
		Product user3 = new Product("Iphone pro",88000,"Electronics");
		Product user4 = new Product("Iphone max",208000,"Electronics");
		Product user5 = new Product("Iphone ultra",59878000,"Electronics");
		
		Product[] product = new Product[6];
		
		product[0] = user1;
		product[1] = user1;
		product[2] = user1;
		product[3] = user1;
		product[5] = user1;
		
		for(int index= 0; index<product.length;index++) {
			if(product[index].price<15000) {
				System.out.println(product[index].name+""+product[index].price+""+product[index].category);
			}
		}
	}
}
