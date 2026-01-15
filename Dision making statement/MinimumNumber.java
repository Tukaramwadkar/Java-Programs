//Q15. Write a java program to find the minimum between two numbers. 

import java.util.*;
public class MinimumNumber
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Integer here");
		int a=sc.nextInt();
		System.out.println("Enter Integer here");
		int b=sc.nextInt();
		
		if(a<b)
		{
		System.out.println(a+ " is minimum" );
		}
		else
		{
		System.out.println(b+ " is minimum");
		}
	}
}


//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac MinimumNumber.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java MinimumNumber
Enter Integer here
45
Enter Integer here
23
23 is minimum
