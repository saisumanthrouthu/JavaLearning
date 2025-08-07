package com.nit.blc.constructor;

public class EmployeeConstructor
{
	private int employeenumber;
	private String employeename;
	private double employeesalary;
	
	
	public EmployeeConstructor(int employeenumber, String employeename, double employeesalary) 
	{
		this.employeenumber = employeenumber;
		this.employeename = employeename;
		this.employeesalary = employeesalary;
	}


	public int getEmployeenumber() {
		return employeenumber;
	}


	public String getEmployeename() {
		return employeename;
	}


	public double getEmployeesalary()
	{
		if(employeesalary==90000)
		{
			System.out.print("Employee is a Developer");
		}
		else if(employeesalary==60000)
		{
			System.out.print("Employee is a Designer");
		}
		else if(employeesalary==40000)
		{
			System.out.println("Employee is a Tester");
		}
		return employeesalary;
	}
	
	



}
