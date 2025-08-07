package com.nit.blc.day2;

public class Employee {
	 String employeename;
	 String Lastename;
	 int employeeID;
	 double salary;
	 int noOfProjects;
	 
	 public void setEmployeeData(String name,String Lastname,int id,double sal,int Projects)
	 {
		 employeename=name;
		 Lastename=Lastname;
		 employeeID=id;
		 salary=sal;
		 noOfProjects=Projects;
		 
	 }
	 public void displayDetails() 
	 {
		 System.out.println("Name:"+employeename);
		 System.out.println("EmployeeID: "+employeeID);
		 System.out.println("No.projects: "+noOfProjects);
		 System.out.println("Salary: "+salary);
	 }
	 public void calculateSalary()
	 {
		 if(noOfProjects>5 && noOfProjects<10)
		 {
			 salary+=500;
		 }
		 else if(noOfProjects>10 && noOfProjects<20)
		 {
			 salary+=10000;
		 }
		 else if(noOfProjects>=20)
		 {
			 salary+=15000;
		 }
	 }
}
