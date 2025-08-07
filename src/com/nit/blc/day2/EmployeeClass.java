package com.nit.blc.day2;

public class EmployeeClass {
	
	int employeeId;
	String employeeName;
	double employeeSalary;
	 public void setEmployeeInformation(int id,String name,double salary)
	 {
		 employeeId=id;
		 employeeName=name;
		 employeeSalary=salary;
		 
		 
	 }
	 public void getEmployeeInformation() {
		 System.out.println("Enter employee ID: "+employeeId);
		 System.out.println("Enter employee Name: "+employeeName);
		 System.out.println("Enter Employee salary: "+employeeSalary);
	 }
	

}
