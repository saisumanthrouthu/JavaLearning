package com.nit.elc.constructor;

import java.util.Scanner;

import com.nit.blc.constructor.*;

public class ClassMain {

	public static void main(String[] args) {
		
		
          Scanner sc=new Scanner(System.in);
		
		System.out.println("Title Name: ");
		String Titlename= sc.nextLine();
		
		System.out.println("Author Name: ");
		String Authorname=sc.nextLine();
		
		System.out.println("Price: ");
		double price=sc.nextDouble();

		Book b=new Book(Titlename, Authorname, price);
		
		b.applyDiscount(0);
		
		System.out.println(b);
		
		sc.close();

	}

}
