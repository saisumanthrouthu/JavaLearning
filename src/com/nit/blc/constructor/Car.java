package com.nit.blc.constructor;

public class Car
{
   private String model;
   private int year;
   private double price;
   
   public void setCardetails(String model, int year, double price) 
   {
	
	this.model = model;
	this.year = year;
	this.price = price;
   }
   
   public void setCarprice()
   {
	   if(price<0)
	   {
		   System.err.println("Price must be positive integer");
	   }
	   else if(year<2010) {
		   System.err.println("year must be greater than 2010");
	   }
   }

   @Override
   public String toString()
   {
	return "Car [model=" + model + ", year=" + year + ", price=" + price + "]";
   }
   
   

}
