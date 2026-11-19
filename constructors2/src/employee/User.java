package employee;

public class User {

	public static void main(String[]args)
	{
		Employee e1 = new Employee();
		System.out.println(e1.name+""+e1.salary+""+"department: "+e1.department);
		
		Employee e2 = new Employee ("Abhishek",5000);
		System.out.println (e2.name+""+e2.salary);
		
		
		Employee e3 = new Employee("Rahul",6000,"IT");
		System.out.println("Name :"+e3.name  +"  "+"Salary: "+e3.salary +" "+"Department:"+e3.department);
	}
}
