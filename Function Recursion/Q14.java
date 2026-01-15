//14. Write a program to calculate the nth triangular number using recursion. 

public class Q14
{
	public static void main(String [] x)
	{
		int n=1;
		triangularNum(n);
	}
	static void triangularNum(int n)
	{
		if(n>5)
		{
			return;
		}
		int T=n*(n+1)/2;
		System.out.println("triangular number is "+n+ "="+T);
		triangularNum(n+1);	
	}
}