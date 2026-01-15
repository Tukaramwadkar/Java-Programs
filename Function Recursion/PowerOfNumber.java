// 3. Write a program to calculate the power of a number (x^n) using recursion.

public class PowerOfNumber
{
	public static void main(String [] args)
	{
		int x=2;
		int n=5;
		
		System.out.println(x+ "^" +n+ "="  +power(x,n));
	}
	static int power(int x,int n)
	{
		if(n==0)
		{
			return 1;
		}
		return x*power(x,n-1);
	}
}