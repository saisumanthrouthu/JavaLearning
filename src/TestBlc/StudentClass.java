package TestBlc;

public class StudentClass 
{
	int studentid;
	String studentname;
	int studentage;
	
	
	public StudentClass(int studentid, String studentname, int studentage)
	{
		
		this.studentid = studentid;
		this.studentname = studentname;
		this.studentage = studentage;
	}
	
	public void displaystudentdetails()
	{
		System.out.println("Enter Student ID: "+studentid);
		System.out.println("Enter student NAME: "+studentname);
		System.out.println("Enter student AGE: "+studentage);
		
	}
	
}
