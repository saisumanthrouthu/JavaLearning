package testElc;

import java.util.*;

import TestBlc.Student;

public class TestStudent {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=Integer.parseInt(sc.nextLine());
		for(int i=1;i<n;i++)
		{
			Student sai=Student.createStudentObject();
			System.out.println(sai);
		}
		sc.close();
	}

}
