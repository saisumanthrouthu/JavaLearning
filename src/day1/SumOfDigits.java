package day1;

public class SumOfDigits {

	public static void main(String[] args) {
		
		int n=Integer.parseInt(args[0]);
	
		
		if(n<0) {
			System.out.println("printf-3");
		}
		else if(n>99) 
		{
			System.out.println("printf-2");
			
		}
		else if(n>=0 && n<=9) {
			System.out.println("printf-1");
		}
		else if(n>=10 && n<=99) {
			System.out.println("printf 7");
		}
	

	}

}
