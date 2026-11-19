package employee;

public class Employee 
{
  public String name;
  public  int salary;
  public String department;
  
  public Employee() 
  {
	  
  } 
  public Employee(String name,int salary)
  {
	  this.name = name;
	  this.salary= salary;
  } 
    public  Employee (String name,int salary,String department)
    {
    	this.name =name;
    	this.salary = salary;
    	this.department = department;
    }
}
