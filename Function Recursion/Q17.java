//17. Write a program to find the sum of squares of first n natural numbers using recursion.

public class Q17
{
	public static void main(String [] x)
	{
		int n=1;
		int sum=0;
		sumSquare(n,sum);
	}
	static void sumSquare(int n,int sum)
	{
		if(n>15)
		{
			System.out.println("sum of squares is " +sum);
			return;
		}
		int squares=n*n;
		sumSquare(n+1,sum+squares);
	}
}
		
		
		
/* C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\Function Recursion>javac Q17.java

C:\Users\Tukaram Wadkar\OneDrive\Desktop\Java program\Function Recursion>java Q17
sum of squares is 1240 */
