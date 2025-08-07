package com.nit.blc.constructor;

public class Rectangle 
{
	private double width;
	private double height;
	
	
	public Rectangle(double width, double height) 
	{
		
		this.width = width;
		this.height = height;
	}
	public double getArea()
	{
		if(width<0) {
			System.err.println("Invalid Case: Negative width");
			System.exit(0);
		}
		return height*width;
		
	}
	public double getPerimeter()
	{
		return 2*(height+width);
	}
	 
	
	
	

}
