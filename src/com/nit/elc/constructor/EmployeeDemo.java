package com.nit.elc.constructor;
import java.util.*;

import com.nit.blc.constructor.Employee;


public class EmployeeDemo {

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employeeNumber: ");
		int employeeNumber=Integer.parseInt(sc.nextLine());
		
		
		System.out.println("Enter employeeName: ");
		String employeeName=sc.nextLine();
		
		
		
		System.out.println("Enter employeeSalary:  ");
		double employeeSalary=sc.nextDouble();
	  
		
		Employee sai=new Employee();
		sai.setEmployeeDetails(employeeNumber, employeeName, employeeSalary);
		sai.calculateSalaryIncrement();
		sai.getEmployeeDetails();
//		System.out.println(sai);
		sc.close();
	

	}

}
