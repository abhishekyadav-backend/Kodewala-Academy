package Day_3;

public class CarTest {

	public static void main(String[]args) {
		Car c1 = new Car("Toyota","Fortuner",40000000);
		Car c2 = new Car("Honda","City",150000);
		
		System.out.println(c1.brand+"  "+c1.model+"  "+c1.price);
		System.out.println(c2.brand+"  "+c2.model+"  "+c2.price);
		
	}
}
