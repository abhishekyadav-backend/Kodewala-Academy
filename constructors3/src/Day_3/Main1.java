package Day_3;

public class Main1 {
	public static void main(String[] args) {

		Employee e1 = new Employee(101, "Amit", 30000);
		Employee e2 = new Employee(102, "Ajay", 4000);

		System.out.println(e1.employeeId + " " + e1.name + " " + e1.salary);
		System.out.println(e2.employeeId + " " + e2.name + " " + e2.salary);
	}
}
