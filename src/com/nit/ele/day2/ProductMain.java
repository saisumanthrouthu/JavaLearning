package com.nit.ele.day2;
import java.util.*;

import com.nit.blc.day2.ProductClass;

public class ProductMain {

	public static void main(String[] args)
	{ 
		Scanner sc=new Scanner(System.in);
		int id=Integer.parseInt(sc.nextLine());
		String name=sc.nextLine();
		double price=sc.nextDouble();
		ProductClass fan=new ProductClass();
		
        fan.setProductInformation(id, name, price);
        sc.close();

	}
}
