public class FibonacciSeries
{
	public static void main(String [] x)
	{
		int n=6;
		System.out.println("Fibonacci Series are :");
		for(int i=0;i<n; i++)
		{
			System.out.print(fibonacci(i));
		}
	}
	static int fibonacci(int n)
	{
		if(n==0)
			return 0;
		if(n==1)
			return 1;
			
		return fibonacci(n-1)+fibonacci(n-2);
	}
}
		
		