//18. Write a program to calculate the nth term of an arithmetic series using recursion.


public class Q18
{
	public static void main(String [] x)
	{
		int a=1;
		int d=2;
		int n=10;
		arithmeticSeries(n);
		
	}
	static int arithmeticSeries(int a, int d, int n)
	{
		if(n==1)
		{
			return a;
		}
		System.out.println("arithmetic series is" +n);
		arithmeticSeries(a,d,n-1)+d;
	}
}
