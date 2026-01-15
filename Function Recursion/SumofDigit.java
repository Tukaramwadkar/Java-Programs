//9. Write a program to calculate the sum of digits of a given number using recursion. 

public class SumofDigit
{
	/*
	public static void main(String [] x)
	{
		int num=145825672;
		int sum=0;
		calDigit(num,sum);
		
	}
	static void calDigit(int num, int sum)
	{
		if(num==0)
		{
			System.out.print(sum+ " ");
			return;
		}
		calDigit(num/10, sum+num%10);
	}
}
*/


	public static void main(String [] x)
	{
		int num=145825672;
		int sum=calDigit(num);
		System.out.println("sum of digit are " +sum);
		
	}
	static int calDigit(int num)
	{
		if(num==0)
		{
			
			return 0;
		}
		return(num%10) +calDigit( num/10);
	}
}