//19. Write a program to find the sum of factorials from 1 to n using recursion.

public class Q19
{
	public static void main(String [] x)
	{
		int n=5;
		int res=sumFactorial(n);
		System.out.println("sum of factorial of 1 to " +n+ " is " +res);
		
	}
	static int factorial(int n)
	{
		if(n==0 || n==1)
		{
			return 1;
		}
		return n*factorial(n-1);
	}
	
	static int sumFactorial(int n)
	{
			
		if(n==1)
		{
			return 1;
		}
		return factorial(n)+sumFactorial(n-1);
	}
}


/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\Function Recursion>javac Q19.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\Function Recursion>java Q19
sum of factorial of 1 to 5 is 153 */
