 package Practice;

public class StudentDrive {
	public static void main(String[]args) {
		 
		 Student user1 = new Student("Abhishek",100,"java");
		 Student user2 = new Student("Avi",50,"java");
		 Student user3 = new Student("Abhi",60,"java");
		 Student user4 = new Student("Abhishek",80,"java");
		 
		 Student[] student = new Student[4];
		    
		   student[0] = user1;
		   student[1] = user2;
		   student[2] = user3;
		   student[3] = user4;
		   
		   for(int index = 0 ;index<student.length;index++)
		   {
			   if(student[index].marks>=60) {
				   System.out.println(student[index].name+" "+student[index].marks+" "+student[index].course);
			   }
		   }
	 }
	}


