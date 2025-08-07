package day1;

public class MultipleOfNumber {

	public static void main(String[] args) 
	{
		int n=Integer.parseInt(args[0]);
		int a;
		
		if(n<0 || n==0) {
			System.out.println("-1");
		}
		else if(n>0)
		{
			a=(n/100+1)*100;
			System.out.println("next multiple of the given number"+a);
			
		}

	}

}
