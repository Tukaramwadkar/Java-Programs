// 13. Write a function to generate the Fibonacci series up to n terms.



import java.util.*;
public class GenFibonacciSeries
{
	
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n th term");
		int n=sc.nextInt();
		genFibonacci(n);
	}
	static void genFibonacci(int n)
	{
		int first=0, second=1;
		System.out.println("Fibonacci are:");
		for(int i=1; i<=n; i++)
		{
			System.out.print(first+ " ");
			int next=first+second;
			first=second;
			second=next;
		}
	}
}
	
		
