package testElc;

import java.util.*;

import TestBlc.StudentClass;


public class StudentDemo {

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("ID");
		int Studentid=Integer.parseInt(sc.nextLine());
		
		System.out.println("Name");
		String Studentname=sc.nextLine();
		
		System.out.println("Age");
		int Studentage=sc.nextInt();
		
		
	    StudentClass sai = new StudentClass(Studentage, Studentname, Studentage);
	    sai.displaystudentdetails();
	   
		
	
		sc.close();
	}

}
