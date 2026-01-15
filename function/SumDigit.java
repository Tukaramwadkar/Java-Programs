//2. Write a function to find the sum of digits of a given number. 

public class SumDigit
{
/*
	public static void main(String [] x)
	{
		int num=123;
		isSum(num);
	}
	static void isSum(int num)
	{
		int sum=0;
		while(num!=0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println("Sum of digti is " +sum);
	}
}
*/			
			
	public static void main(String [] x)
	{
		int num=112233;
		int res=isSum(num);
		System.out.println("Sum of digti is " +res);
	}
	static int isSum(int num)
	{
		int sum=0;
		while(num!=0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		return sum;
	}
}