//15. Write a program to find the sum of even numbers up to n using recursion.

public class Q15
{
	public static void main(String [] x)
	{
		int n=1;
		int sum=0;
		evenSum(n,sum);
	}
	static void evenSum(int n, int sum)
	{
		if(n>10)
		{
			System.out.println("sum of even numbers is " +sum);
			return;
		}
		evenSum(n+1,sum+(n%2==0? n :0));
	}
}