//1. Find Maximum of Two Numbers 
 // ○ Write a function findMax(int a, int b) that returns the maximum of two 
 //numbers. 
 // ○ Call this function in main() and print the result. 
 
public class FindMax
{
	// main method
	public static void main(String [] x)
	{
		int num1=25;
		int num2=45;
		
		int result=findMax(num1, num2);
		System.out.println("Maximum number is:" +result);
	}
	// function to find maximum of two numbers
	public static int findMax(int a, int b)
	{
		if(a>b)
		{
			return a;
		}
		else
		{
			return b;
		}
	}
}