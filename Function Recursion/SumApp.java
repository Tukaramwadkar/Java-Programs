//2. Write a program to find the sum of first n natural numbers using recursion. 


public class SumApp
{
	public static void main(String [] x)
	{
		int n=5;
		System.out.println("Sum of n th number is:" +sum(n));
	}
	static int sum(int n)
	{
		if(n==1)
		{
			return 1;
		}
		return n+sum(n-1);
	}
}





/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\Function Recursion>javac SumApp.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\Function Recursion>java SumApp
Sum of n th number is:15 */