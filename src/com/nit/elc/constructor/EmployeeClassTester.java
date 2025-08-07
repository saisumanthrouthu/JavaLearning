package com.nit.elc.constructor;

import java.util.*;


import com.nit.blc.constructor.EmployeeClass;

public class EmployeeClassTester {

	public static void main(String[] args) 
	{	
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("First Name: ");
		sc.nextLine();
		
		System.out.println("Last Name: ");
		String lastname=sc.nextLine();
		
		System.out.println("EmployeeId: ");
		Integer.parseInt(sc.nextLine());
		
		System.out.println("Salary: ");
		double salary=sc.nextDouble();
		
		System.out.println("NoOfProject: ");
		int noOfprojects=sc.nextInt();
		
		
		EmployeeClass sai=new EmployeeClass(lastname, lastname, noOfprojects, salary, noOfprojects);
		sai.calculateSalary();
		System.out.println(sai);
		
		
		sc.close();
	
	}

}
