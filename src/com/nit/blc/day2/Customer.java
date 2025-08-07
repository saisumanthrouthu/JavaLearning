package com.nit.blc.day2;

public class Customer {
	
	private String customerName;
	private int accountNumber;
	private double currentBalance;
	static String bankName=",AXISBANK,";
	static String bankAddress="PALAKOLLU,";
	static String bankIFSCCode="AXISINBB194";
	
	
	
	public void setCustomerDeatils(String name,int accNumber,double balance)
	{
		customerName=name;
		accountNumber=accNumber;
		currentBalance=balance;

	}
	public void withdraw(double amount)
	{
		if(amount>currentBalance)
		{
		
			System.err.println("You have insufficient balance");
		}
			else
			{
				currentBalance=currentBalance-amount;
			}
	
	}
	public void deposit(double amount)
	{
		if(amount<=0)
		{
			System.err.println("error message");
		}
		else 
		{
			currentBalance=currentBalance+amount;
			
		}
		
	}
	public void currentBalance()
	{
		System.out.println(" Current balance"+currentBalance);
	}
	@Override
	public String toString() {
		return "Customer [customerName=" + customerName + ", accountNumber=" + accountNumber + ", currentBalance="
				+ currentBalance +bankName+bankAddress+bankIFSCCode +"]";
	}
    
//	public void displaydetails()
//	{
//		System.out.println("Enter CustomerName: "+customerName);
//		 System.out.println("Enter AccountNumber: "+accountNumber);
//		 System.out.println("currentBalance: "+currentBalance);
//		 System.out.println("deposit: "+currentBalance);
//		
//	}

}
