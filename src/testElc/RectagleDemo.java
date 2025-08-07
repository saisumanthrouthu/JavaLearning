package testElc;

import java.util.Scanner;

import TestBlc.RectangleTest;

public class RectagleDemo {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("height of  rectangle: ");
		double height=sc.nextDouble();
		
		
		System.out.println("Width of  rectangle: ");
		double width=sc.nextDouble();
		
		
		
		RectangleTest r =new RectangleTest(height, width);
			System.out.println(r.getarea());	
				System.out.println(r.getPerimeter());
		sc.close();

	}

}
