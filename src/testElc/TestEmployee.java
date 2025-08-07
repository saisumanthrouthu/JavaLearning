package testElc;

import java.util.Scanner;

import TestBlc.EmployeeBlc;

public class TestEmployee {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
   System.out.println("enter how many objects ");
   int n=sc.nextInt();
   for(int i=1;i<=n;i++) {
	   EmployeeBlc e=EmployeeBlc.createEmployeeObject();
	   System.out.println(e);
	   System.out.println(e.calculateAnnualSalary());
	  
   }
		
	}

}
