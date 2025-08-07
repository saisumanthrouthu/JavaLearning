package SwitchCases;

import java.util.Scanner;

//import sun.security.ec.ECOperations.PointMultiplier.Default;

public class NewCalculator {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Entyer the x value: ");
		int  x=sc.nextInt();
		System.out.println("Enter the y value: ");
		int y=sc.nextInt();
		System.out.println("Enter the opration: ");
		String O=sc.next().toUpperCase();
		switch(O)
		{
		case "ADD"->System.out.println(x+y);
		case "SUB"->System.out.println(x-y);
		case "MUL"->System.out.println(x*y);
		case "DIV"->{
			if(y==0)
			{
				 System.out.println("y cannot be 0");
			}else
			{
				System.out.println(x/y);
			}
		}
		default-> System.out.println("Invalid operation");
		}
		
		

	}

}
