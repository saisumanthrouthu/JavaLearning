package com.nit.blc.constructor;

public class Book 
{
	private String title;
	private String author;
	private double price;

	public Book(String title, String author, double price)
	{
		
		if(price<0) {
			System.out.println("Error : Book Price cannot be negative.");
			this.title = "Negative Price Book";
			this.author = "No Author";
			this.price = price;	
		}
		else {
			this.title = title;
			this.author = author;
			this.price = price;
		}
		
	}
	
	public void applyDiscount(double discountPercentage) 
	{
		if(discountPercentage<0) {
			System.out.println("Error: Invalid discount percentage.");
		}
		else {
			price = price-(price*discountPercentage/100);
		}
		
	}
	
	
	@Override
	public String toString() {
		return "Book [title=" + title + "\nauthor=" + author + "\nprice=" + price + "]";
	}
	
	
}
