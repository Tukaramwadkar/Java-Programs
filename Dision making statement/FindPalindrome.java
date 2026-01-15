// Q22. Write a java program to check whether a number is palindrome or not.  

import java.util.*;
public class FindPalindrome
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number here");
		int num=sc.nextInt();
		
		int d=num;
		int d1=num/100;
		int d2=num/10%10;
		int d3=num%10;
		
		int d4=d1*100+d2+10+d3;
		
		if (d4==num)
		{
		System .out.println("Number is neon");
		}
		else
		{
		System.out.println("Number is not neon");
		}
	}
}
		