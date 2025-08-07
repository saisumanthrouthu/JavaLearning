package com.nit.ele.day2;
import java.util.*;
import com.nit.blc.day2.Employee;

public class EmployeeELC {

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first name: ");
		String employeename=sc.nextLine();
		
		System.out.println("Enter Employee ID: ");
		int employeeID=Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Employee NoOfProjects: ");
		int noOfProjects=Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Employee Salary: ");
		int salary=Integer.parseInt(sc.nextLine());
		
		
		Employee sai =new Employee();
		sai.setEmployeeData(employeename, employeename, employeeID, salary, noOfProjects);
		
		sai.calculateSalary();
		sai.displayDetails();
		

	
		
		sc.close();

	}

}
