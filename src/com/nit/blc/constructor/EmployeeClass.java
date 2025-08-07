package com.nit.blc.constructor;

public class EmployeeClass 
{
	private String firstname;
	private String lastname;
	private int employeeId;
	private double salary;
	private int noOfprojects;
	

	
	public EmployeeClass(String firstname, String lastname, int employeeId, double salary, int noOfprojects)
	{
		
		this.firstname = firstname;
		this.lastname = lastname;
		this.employeeId = employeeId;
		this.salary = salary;
		this.noOfprojects = noOfprojects;
	}

	public void calculateSalary()
	{
		double increment=0.00;
		if(noOfprojects>=5 && noOfprojects<10)
		{
			increment=5000;
			
			//salary=salary+increment;
			
		}
		else if(noOfprojects>=10 && noOfprojects<20)
		{
			increment=10000;
			//System.out.println("Incremnet salary: "+increment);
			//salary=salary+increment;
			//System.out.println("Update salary: "+salary);
		}
		else if(noOfprojects>=20)
		{
			increment=20000;
			//System.out.println("Incremnet salary: "+increment);
			//salary=salary+increment;
			//System.out.println("Update salary: "+salary);
			
		}
		else if(noOfprojects<0)
		{
			System.err.println("Invalid");
			System.exit(0);
		}
		System.out.println("Incremnet salary: "+increment);
		System.out.println("Updated salary: "+(salary+increment));
		
	}

	@Override
	public String toString()
	{
		return "EmployeeClass [firstname=" + firstname + ", lastname=" + lastname + ", employeeId=" + employeeId
				+ ", salary=" + salary + ", noOfprojects=" + noOfprojects + "]";
	}
	
	

}
