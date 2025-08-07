package com.nit.elc.constructor;

import java.util.Scanner;

import com.nit.blc.constructor.EmployeeConstructor;

public class EmployeeConstructorElc {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Employee Number: ");
		int Number=Integer.parseInt(sc.nextLine());
		
		
		System.out.println("Enter Employee Name: ");
		String name=sc.nextLine();
		
		
		System.out.println("Enter Employee salary: ");
		double salary=sc.nextDouble();
		
		EmployeeConstructor sai=new EmployeeConstructor(Number, name, salary);
		System.out.println("Enter Employee Number: "+Number);
		System.out.println("Enter Employee Name: "+name);
		System.out.println("Enter Employee Salary: "+salary);
		
		sai.getEmployeenumber();
		sai.getEmployeename();
		sai.getEmployeesalary();
		sc.close();
		
		
	
		
		
		

	}

}
