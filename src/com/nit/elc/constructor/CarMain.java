package com.nit.elc.constructor;
import java.util.*;

import com.nit.blc.constructor.Car;
public class CarMain {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter Car Model: ");
		String model=sc.nextLine();
		
		System.out.println("Enter car Manufacturing year: ");
		int year=Integer.parseInt(sc.nextLine());
		
		
		System.out.println("Enter Car Price : ");
		double price=sc.nextDouble();
		
		Car tata =new Car();
		tata.setCardetails(model, year, price);
		tata.setCarprice();
		
		System.out.println(tata);
		
		
		sc.close();

	}

}
