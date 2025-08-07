package com.nit.blc.constructor;

public class Employee {
	
	int employeeNumber ;
	String employeeName ;
	double employeeSalary;
	
	
	public void setEmployeeDetails(int employeeNumber, String employeeName, double employeeSalary)
	{
		
		this.employeeNumber = employeeNumber;
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
	}
	
	
	public void calculateSalaryIncrement()
	{
		
		double increment=0.0;
		if(employeeSalary<50000)
		{
			increment=(employeeSalary*0.10);
			System.out.println("Employee salary Incremented by: "+increment);
			employeeSalary=employeeSalary+increment;
			System.out.println("Updated salary: "+employeeSalary);

		}
		else if(employeeSalary>=50000 && employeeSalary<=80000)
		{
			increment=(employeeSalary*0.07);
			System.out.println("Employee salary Incremented by: "+increment);
			employeeSalary=employeeSalary+increment;
			System.out.println("Updated salary: "+employeeSalary);
		}
		else if(employeeSalary>80000)
		{
			increment=(employeeSalary*0.05);
			System.out.println("Employee salary Incremented by: "+increment);
			employeeSalary=employeeSalary+increment;
			System.out.println("Updated salary: "+employeeSalary);
		}

	}


//	@Override
//	public String toString()
//	{
//		return "Employee [employeeNumber=" + employeeNumber + ", employeeName=" + employeeName + ", employeeSalary="
//				+ employeeSalary + "]";
//	}
	
	
	public void getEmployeeDetails()
	{
		System.out.println("employeeNumber: "+employeeNumber);
		System.out.println("employeeName: "+employeeName);
		System.out.println("employeeSalary: "+employeeSalary);	
	}

}
