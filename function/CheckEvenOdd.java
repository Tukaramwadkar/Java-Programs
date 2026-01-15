//If number is even print true or odd print flase


import java.util.*;
public class CheckEvenOdd
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("If number is even print true otherwise flase");
		System.out.println("Enter number to check");
		int n=sc.nextInt();
		isEven(n);
		
	}
	public static void isEven(int n)
	{   
		if(n%2==0)
		{
			System.out.println(true);
		}
		else
			System.out.println(false);
		
	}
}