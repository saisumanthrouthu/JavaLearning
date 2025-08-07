package day1;

public class Pallindrome {

	public static void main(String[] args)
	{
		int n=Integer.parseInt(args[0]);
		int t,rev=0,rem;
		t=n;
		if(n==0 || n==1) {
			System.out.println("print -1");
			
		}
		else if(n==-1)
		{
			System.out.println("The given number is -ve kindly provide the +ve number only");
		}
		else if(n==-2) 
		{
			System.out.println("that this program can check the operation for the 3 number only.");
			
		}
		else if(n>100 && n<999)
		{
			while(n!=0)
			{
				rem=n%10;
				rev=rev*10+rem;
				n=n/10;
				
			}
			if(t==rev) 
			{
				System.out.println("pallindrome is"+t);
			}
			else 
			{
				System.out.println("not a pallindrome");
			}
		}
			else {
				System.out.println("this program can check the operation for the 3 number only.");
			}
		}
		
	    
		
	}


