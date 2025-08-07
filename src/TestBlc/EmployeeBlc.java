package TestBlc;

import java.util.*;
public class EmployeeBlc 
{
	private String name;
	private int id;
	private String department;
	private double salary;
	
	public EmployeeBlc(String name, int id, String department, double salary) {
		super();
		this.name = name;
		this.id = id;
		this.department = department;
		this.salary = salary;
	}

	public static EmployeeBlc createEmployeeObject()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee name: ");
		String name=sc.nextLine();
		
		System.out.println("Enter employee id: ");
		int id=Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter employee department: ");
		String department=sc.nextLine();
		
		System.out.println("Enter employee Salary: ");
		double salary=sc.nextDouble();
		
		return new EmployeeBlc(name,id,department,salary);
	}

	@Override
	public String toString() {
		return "EmployeeBlc [name=" + name + ", id=" + id + ", department=" + department + ", salary=" + salary + "]";
	}
	public double calculateAnnualSalary() {
		double bonus=0;
		switch(department) {
		case "sales"->{
			bonus=(salary*12*0.1)+salary*12;
		}
		case"Engineering"->{
			bonus=(salary*12*0.5)+salary*12;
		}
		case"HR"->{
			bonus=(salary*12*0.08)+salary*12;
		}
		case"Other"->{
			bonus=(salary*12*0.05)+salary*12;
		}
		}
		return bonus;
	}
	

}
