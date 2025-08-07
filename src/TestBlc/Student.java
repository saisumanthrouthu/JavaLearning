package TestBlc;

import java.util.*;
public class Student
{
	private String name;
	private int age;
	private String grade;
	
	
	public Student(String name, int age, String grade) 
	{
		super();
		this.name = name;
		this.age = age;
		this.grade = grade;
	}
	
	public static Student createStudentObject()
	{
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter student name: ");
	   String name=sc.nextLine();
	   
	   System.out.println("Enter student ID: ");
	   int id=Integer.parseInt(sc.nextLine());
	   
	   System.out.println("Enter student grade: ");
	   String grade=sc.nextLine();
	   return new Student(name, id, grade);
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", grade=" + grade + "]";
	}
	
}
