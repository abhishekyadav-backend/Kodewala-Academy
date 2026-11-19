package Practice;

public class Employee {

	String name;
	int Id;
	double salary;

	Employee() {
		this("Unknow");
	}

	Employee(String name) {
		this(name, 0, 0);
	}

	Employee(String name, int Id, double salary) {
		this.name = name;
		this.Id = Id;
		this.salary = salary;
	}

	public static void main(String[] args) {
		Employee e1 = new Employee();
		Employee e2 = new Employee("Abhishek");
		Employee e3 = new Employee("Abhi", 101, 5000.0);

		System.out.println(e1.name);
		System.out.println(e2.name + " " + e2.Id + " " + e2.salary);
		System.out.println(e3.name + " " + e3.Id + "  " + e3.salary);

	}
}
