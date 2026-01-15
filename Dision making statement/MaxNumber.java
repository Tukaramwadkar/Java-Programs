//Q11. Write a java program to find a maximum between three numbers. 

import java.util.*;
public class MaxNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int num1=sc.nextInt();
		
		System.out.println("Enter second number");
		int num2=sc.nextInt();
		
		System.out.println("Enter third number");
		int num3=sc.nextInt();
		
		int max;
		
		if(num1>num2  && num1>num3)
		{
		max=num1;
		}
		else if(num2>3  && num2>num1)
		{
		max=num2;
		}
		else
		{
		max=num3;
		}
		System.out.println("Maximum number is" +max);
	}
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MaxNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MaxNumber
Enter first number
45
Enter second number
56
Enter third number
55
Maximum number is56
