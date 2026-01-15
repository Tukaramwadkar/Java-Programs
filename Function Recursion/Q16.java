//16. Write a program to print the digits of a number in reverse order using recursion. 

public class Q16
{
	public static void main(String [] x)
	{
		int num=1234;
		System.out.println("Digit in reverse order is");
		printDigit(num);
	
	}
	static void printDigit(int num)
	{
		if(num==0)
		{
			return;
		}
		int digit=num%10;
		System.out.print(" " +digit);
		printDigit(num/10);
		
	}
}
		