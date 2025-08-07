package com.nit.elc.constructor;
import java.util.*;

import com.nit.blc.constructor.Rectangle;
public class Rectangleobject {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Width of rectangle: ");
		double width=sc.nextDouble();
		
		
		
		System.out.println("Enter the height of rectangle: ");
		double height=sc.nextDouble();
		
		
		Rectangle R= new Rectangle(width, height);
		System.out.println("Area of Rectangle: "+R.getArea());
		System.out.println("Perameter of Rectangle: "+R.getPerimeter());
		
		sc.close();

	}

}
