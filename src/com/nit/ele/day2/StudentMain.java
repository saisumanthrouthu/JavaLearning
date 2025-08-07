package com.nit.ele.day2;
import java.util.*;
import com.nit.blc.day2.StudentClass;

public class StudentMain {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student id:");
		int studentId= Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter student Name:");
		String studentname=sc.nextLine();
		
		System.out.println("Enter student Marks:");
		int studentmarks=Integer.parseInt(sc.nextLine());
		
		
		StudentClass sai =new StudentClass();
		sai.setStudentData(studentId, studentname , studentmarks);
	
		sai.calculateGrade();
		System.out.println(sai.displayDetails());
     sc.close();
		

	}

}
