//1. Write a program to calculate the factorial of a given number using recursion.


public class factorial
{
	public static void main(String [] x)
	{
		int num=5;
		System.out.println("factorial of"+num+ "is:" +factorial(num));
	}
	public static int factorial(int n)
	{
		if(n==0 || n==1)
			return 1;
		
		return n*factorial(n-1);
	}
}