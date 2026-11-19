package Practice;

public class BankDriver {
public static void main(String[]args)
{
	Customer user1 = new Customer("Abhi",5789000,"Saving");
	Customer user2 = new Customer("Sachin",90,"Saving");
	Customer user3 = new Customer("Abhishek",89,"Saving");
	Customer user4 = new Customer("Avinahs",789000,"Saving");
	Customer user5 = new Customer("Rohit",900,"Curent");
	
	Customer[] cust = new Customer[5];
	
	cust [0] = user1;
	cust [1] = user2;
	cust [2] = user3;
	cust [3] = user4;
	cust [4] = user5;

	for(int index = 0; index<cust.length;index++) 
	{
		if(cust[index].balance<5000)
		{
			System.out.println(cust[index].name+" "+cust[index].balance+" "+cust[index].accountType);
		}
		
	}
}
}
