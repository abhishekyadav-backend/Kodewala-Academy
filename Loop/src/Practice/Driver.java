package Practice;

public class Driver {
 public static void main(String[]args)
 {
	 Employee user1 = new Employee("Rahul",25000,"IT");
	 Employee user2 = new Employee("Abhi",65000,"IT");
	 Employee user3 = new Employee("abhishek",35000,"IT");
	 Employee user4 = new Employee("Rohit",15000,"IT");
	 
	 Employee[] employee = new Employee[4];
	 
	 employee[0] = user1;
	 employee[1] = user2;
	 employee[2] = user3;
	 employee[3] = user4;
	 
	 for(int index =0; index<employee.length; index ++)
	 {
		 if(employee[index].salary<30000) {
			 System.out.println(employee[index].name+" "+employee[index].salary+" "+employee[index].department);
		 }
	 }
 }
}
