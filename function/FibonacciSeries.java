// 7. Fibonacci Series (n terms) 
//	○ Write a function printFibonacci(int n) that prints the first n terms of the 
//	Fibonacci series. 
//	○ Example: Input 5 → 0 1 1 2 3.

public class FibonacciSeries
{
	public static void main(String [] x)
	{
		int n=5;
		int a=0;
		int b=1;
		
		System.out.println("fibonacci are");
		printFibonacci(n,a,b);
	}
	public static void printFibonacci(int n,int a, int b)
	{
		System.out.print(a+ " " +b+ " ");
		for(int i=2;i<n;i++)
		{
			int temp=a+b;
			System.out.print(temp+ " ");
			a=b;
			b=temp;
			
		}
	}
}