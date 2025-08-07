package com.nit.ele.day2;
import java.util.*;

import com.nit.blc.day2.Customer;


public class BankCustomer {

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter customerName: ");
		String customerName=sc.nextLine();
		
		System.out.println("Enter accountNumber: ");
		int accountNumber=Integer.parseInt(sc.nextLine());
		
		
		System.out.println("Enter currentBalance: ");
		double currentBalance=sc.nextDouble();
		
	
		
		
	        Customer Sai=new Customer();
		   Sai.setCustomerDeatils(customerName, accountNumber, currentBalance);
		   Sai.currentBalance();
		   Sai.withdraw(10000);
		   Sai.currentBalance();
		   Sai.deposit(500);
		   Sai.currentBalance();
           System.out.println(Sai);		
//		   Sai.displaydetails();
		
		sc.close();
	}

}
