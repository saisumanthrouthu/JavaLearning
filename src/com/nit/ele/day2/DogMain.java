package com.nit.ele.day2;

import com.nit.blc.day2.DogClass;
import java.util.*;

public class DogMain {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		DogClass d=new DogClass();
		
		d.name=sc.next();
		System.out.println(d.name);
		
		d.height=sc.nextDouble();
		System.out.println(d.height);
		
		
		d.age=sc.nextInt();
		System.out.println(d.age);
		
		
		d.getDogInformation();
		d.bark();
		sc.close();
		
		

	}

}
