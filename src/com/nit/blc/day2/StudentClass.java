package com.nit.blc.day2;

public class StudentClass {
	int studentId;
	String studentname;
	int studentmarks;
	
	public void setStudentData(int id,String name,int marks)
	{
		studentId = id;
		studentname=name;
		studentmarks=marks;
	}
	public void calculateGrade()
	{
		if(studentmarks>=90)
		{
			System.out.println("grade is set to A");
		}
		else if(studentmarks>=81 && studentmarks<=90) 
		{
			System.out.println("grade is set to B");
		}
		else if(studentmarks>=71 && studentmarks<=80)
		{
			System.out.println("grade is set to C");
		}
		else if(studentmarks>=61 && studentmarks<=70)
		{
			System.out.println("grade is set to D");
		}
		else if(studentmarks<61)
		{
			System.out.println("grade is set to E");
		}	
	
	}
	public String displayDetails()
	{
		return "[name=" + studentname + ",Id=" + studentId + ",Marks=" + studentmarks + "]" ;
		
	}
	

}
