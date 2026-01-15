// 17. Write a function to check if a number is an automorphic number (last digits = 
// square of number).

import java.util.*;
public class automorphicNumber
{
	
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		isAutomorphic(n);
	}
	static void isAutomorphic(int n)
	{
		int originalnum=n;
		int digit=n%10;
		int square=digit*digit;
		
		if(square==originalnum)
		{
			System.out.println("num is automorphic");
		}
		else
			System.out.println("num is not automorphic");
	}
}